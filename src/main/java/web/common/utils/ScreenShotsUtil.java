package web.common.utils;

import org.apache.commons.io.IOUtils;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.apache.poi.ss.usermodel.Font;   
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;

public class ScreenShotsUtil {

    private final WebDriver driver;

    private static final String SCREENSHOTS_FOLDER = "ScreenShots";
    private static final String EVIDENCE_EXT = "_evidence.xlsx";
    private static final String FILE_EXT = ".png";

    private static final int FONT_SIZE = 30;
    private static final Color WATERMARK_COLOR1 = Color.ORANGE;
    private static final int IMAGE_PADDING = 10;

	private int initRow = 2;
    private int scenarioRow = 2;
    private int imageEndRow = 20;

    private Workbook wb;
    private Sheet sheet;

    public ScreenShotsUtil(WebDriver driver) {
        this.driver = driver;
        createScreenshotsFolder();
    }

    private void createScreenshotsFolder() {
        File folder = new File(SCREENSHOTS_FOLDER);
        if (!folder.exists()) {
            folder.mkdir(); // ignore if exists
        }
    }

    // ================== SCREENSHOT ==================

    public void captureScreenshot(String testCaseName) throws IOException {
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String timestamp = getCurrentTimestamp();
        String path = SCREENSHOTS_FOLDER + "/" + testCaseName + "_" + timestamp + FILE_EXT;

        BufferedImage image = ImageIO.read(screenshot);
        addWatermark(image, timestamp);
        ImageIO.write(image, "png", new File(path));
    }

    private String getCurrentTimestamp() {
        return new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
    }

    private void addWatermark(BufferedImage image, String text) {
        Graphics2D g2d = image.createGraphics();


        g2d.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, FONT_SIZE));
        g2d.drawString("PASSED", 50, 50);
        g2d.setColor(WATERMARK_COLOR1);

        FontMetrics fm = g2d.getFontMetrics();

        int x = image.getWidth() - fm.stringWidth(text) - IMAGE_PADDING;
        int y = image.getHeight() - fm.getHeight() + fm.getAscent() - IMAGE_PADDING;

        g2d.drawString(text, x, y);
        g2d.dispose();
    }

    // ================== EXCEL ==================

    public void saveScreenshotsToExcel(String testCaseName, int executionTime, String status) throws IOException {

        File folder = new File(SCREENSHOTS_FOLDER);
        if (!folder.exists()) {
            throw new IOException("Screenshot folder not found");
        }

        initializeWorkbook(testCaseName);

        addScenarioDetails(testCaseName, executionTime, status);

        addScreenshotsToSheet();

        writeWorkbook(testCaseName);

        deleteScreenshots();
    }

    private void initializeWorkbook(String testCaseName) {
        wb = new XSSFWorkbook();
        sheet = wb.createSheet(testCaseName);
    }

    private void addScenarioDetails(String testCaseName, int executionTime, String status) {

        scenarioRow = initRow + 1;

        Row row = sheet.createRow(scenarioRow);
        row.createCell(0).setCellValue(testCaseName);

        CellStyle style = createStatusStyle(status);
        Cell statusCell = row.createCell(1);
        statusCell.setCellStyle(style);
        statusCell.setCellValue(status);

        row.createCell(2).setCellValue("Execution Time: " + executionTime + " sec");
    }

    private CellStyle createStatusStyle(String status) {

        CellStyle style = wb.createCellStyle();
        Font font = (Font) wb.createFont();

        if ("PASSED".equalsIgnoreCase(status)) {
            ((org.apache.poi.ss.usermodel.Font) font).setColor(IndexedColors.GREEN.getIndex());
        } else {
            ((org.apache.poi.ss.usermodel.Font) font).setColor(IndexedColors.RED.getIndex());
        }

        ((org.apache.poi.ss.usermodel.Font) font).setBold(true);
        style.setFont((org.apache.poi.ss.usermodel.Font) font);

        return style;
    }

    // ================== IMAGE TO EXCEL ==================

    private void addScreenshotsToSheet() throws IOException {
        File[] files = getSortedScreenshotFiles();

        if (files != null) {
            for (File file : files) {
                addImage(file);
            }
        }
    }

    private File[] getSortedScreenshotFiles() {
        File folder = new File(SCREENSHOTS_FOLDER);

        File[] files = folder.listFiles((dir, name) -> name.endsWith(FILE_EXT));

        if (files != null) {
            Arrays.sort(files, Comparator.comparingLong(File::lastModified));
        }

        return files;
    }

    private void addImage(File file) throws IOException {

        try (InputStream is = new FileInputStream(file)) {

            byte[] bytes = IOUtils.toByteArray(is);
            int pictureIdx = wb.addPicture(bytes, Workbook.PICTURE_TYPE_PNG);

            CreationHelper helper = wb.getCreationHelper();
            Drawing<?> drawing = sheet.createDrawingPatriarch();
            ClientAnchor anchor = helper.createClientAnchor();

            anchor.setCol1(0);
            anchor.setRow1(initRow);
            anchor.setCol2(10);
            anchor.setRow2(imageEndRow);

            drawing.createPicture(anchor, pictureIdx);

            initRow = imageEndRow + 3;
            imageEndRow = initRow + 20;
        }
    }

    private void writeWorkbook(String testCaseName) throws IOException {

        try (FileOutputStream fos = new FileOutputStream(
                SCREENSHOTS_FOLDER + "/" + testCaseName + EVIDENCE_EXT)) {

            wb.write(fos);
        } finally {
            wb.close();
        }
    }

    private void deleteScreenshots() throws IOException {

        File[] files = getSortedScreenshotFiles();

        if (files != null) {
            for (File file : files) {
                Files.deleteIfExists(file.toPath());
            }
        }
    }
}