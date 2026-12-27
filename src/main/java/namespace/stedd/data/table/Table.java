package namespace.stedd.data.table;

import namespace.stedd.data.cincout.OutputSystem;
import namespace.stedd.data.table.type.Categorical;
import namespace.stedd.data.type.ExoCollection;
import namespace.stedd.data.type.ExoString;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.FileMagic;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.odftoolkit.odfdom.doc.OdfSpreadsheetDocument;
import org.odftoolkit.odfdom.doc.table.OdfTable;
import org.odftoolkit.odfdom.doc.table.OdfTableRow;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

import static namespace.stedd.data.table.Column.*;
import static namespace.stedd.data.table.Data.Record;

/**
 * Парадигматическая таблица.
 * @author Namespace Stedd
 * @param <C> тип парадигматической колонки
 */
public class Table<C extends Column> {

    /**
     * Подписи индексов.
     */
    protected C indexes;

    /**
     * Список колонок таблицы.
     */
    protected final List<C> columns;

    /**
     * Система вывода информации.
     */
    protected OutputSystem outputSystem;

    /**
     * Правило создания экземпляра таблицы.
     */
    protected CreationRule<C, ? extends Table<C>> tableCreationRule;

    /**
     * Правило создания экземпляра столбца.
     */
    protected Column.CreationRule<C> columnCreationRule;

    /**
     * Правило создания индекса таблицы.
     */
    protected IndexCreationRule indexCreationRule;



    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param columns список столбцов таблицы
     * @param indexes индексы таблицы
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     */
    protected Table(C indexes, List<C> columns, OutputSystem outputSystem, CreationRule<C, ? extends Table<C>> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        this.columns = columns;
        this.outputSystem = outputSystem;
        this.tableCreationRule = tableCreationRule;
        this.columnCreationRule = columnCreationRule;
        this.indexCreationRule = indexCreationRule;
        this.indexes = leadIndexesToRowCount(indexes, getRowCount(this.columns), this.indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param dictionary словарь "столбец-данные"
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     */
    protected <T extends Table<C>> Table(Map<String, List<Data>> dictionary, OutputSystem outputSystem, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        this.columns = dictionaryToList(dictionary, columnCreationRule);
        this.outputSystem = outputSystem;
        this.tableCreationRule = tableCreationRule;
        this.columnCreationRule = columnCreationRule;
        this.indexCreationRule = indexCreationRule;
        this.indexes = getIndexes(getRowCount(this.columns), this.columnCreationRule, this.indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet порядковый номер считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param delimiter разделитель колонок
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     */
    protected Table(String filePath, int sheet, boolean firstRowAsHeader, String delimiter, OutputSystem outputSystem, CreationRule<C, ? extends Table<C>> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        this.columns = fileToList(filePath, sheet, firstRowAsHeader, delimiter, outputSystem, columnCreationRule);
        this.outputSystem = outputSystem;
        this.tableCreationRule = tableCreationRule;
        this.columnCreationRule = columnCreationRule;
        this.indexCreationRule = indexCreationRule;
        this.indexes = getIndexes(getRowCount(this.columns), this.columnCreationRule, this.indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet название считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param delimiter разделитель колонок
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     */
    protected Table(String filePath, String sheet, boolean firstRowAsHeader, String delimiter, OutputSystem outputSystem, CreationRule<C, ? extends Table<C>> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        this.columns = fileToList(filePath, sheet, firstRowAsHeader, delimiter, outputSystem, columnCreationRule);
        this.outputSystem = outputSystem;
        this.tableCreationRule = tableCreationRule;
        this.columnCreationRule = columnCreationRule;
        this.indexCreationRule = indexCreationRule;
        this.indexes = getIndexes(getRowCount(this.columns), this.columnCreationRule, this.indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param indexes индексы таблицы
     * @param columns список столбцов
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @param rows список строк
     * @param <T> тип парадигматической таблицы
     */
    protected <T extends Table<C>> Table(C indexes, List<C> columns, OutputSystem outputSystem, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule, DataRow... rows) {
        this.columns = mergeColumnsAndRows(columns, rows);
        this.outputSystem = outputSystem;
        this.tableCreationRule = tableCreationRule;
        this.columnCreationRule = columnCreationRule;
        this.indexCreationRule = indexCreationRule;
        this.indexes = leadIndexesToRowCount(indexes, rows.length, this.indexCreationRule);
    }



    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param dictionary словарь "столбец-данные"
     * @return парадигматическая таблица
     */
    public static Table<Column> fromDictionary(Map<String, List<Data>> dictionary) {
        return fromDictionary(dictionary, OutputSystem.DEFAULT, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param dictionary словарь "столбец-данные"
     * @param outputSystem система вывода информации
     * @return парадигматическая таблица
     */
    public static Table<Column> fromDictionary(Map<String, List<Data>> dictionary, OutputSystem outputSystem) {
        return fromDictionary(dictionary, outputSystem, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param dictionary словарь "столбец-данные"
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromDictionary(Map<String, List<Data>> dictionary, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return fromDictionary(dictionary, OutputSystem.DEFAULT, tableCreationRule, columnCreationRule, indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param dictionary словарь "столбец-данные"
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromDictionary(Map<String, List<Data>> dictionary, OutputSystem outputSystem, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return tableCreationRule.create(
                dictionaryToList(dictionary, columnCreationRule),
                outputSystem,
                tableCreationRule,
                columnCreationRule,
                indexCreationRule
        );
    }

    /**
     * Преобразование словаря "столбец-данные" в список столбцов с данными.
     * @author Namespace Stedd
     * @param dictionary словарь "столбец-данные"
     * @param columnCreationRule правило создания экземпляра столбца
     * @return список столбцов с данными
     * @param <C> тип парадигматической колонки
     */
    private static <C extends Column> List<C> dictionaryToList(Map<String, List<Data>> dictionary, Column.CreationRule<C> columnCreationRule) {
        List<C> columns = new ArrayList<>();
        for (String columnName : dictionary.keySet()) {
            List<Data> columnData = dictionary.get(columnName);
            columns.add(columnCreationRule.create(columnName, ExoCollection.toArray(columnData, Data.class)));
        }
        return columns;
    }



    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet порядковый номер считываемого листа
     * @return парадигматическая таблица
     */
    public static Table<Column> fromFile(String filePath, int sheet) {
        return fromFile(filePath, sheet, true, OutputSystem.DEFAULT, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet порядковый номер считываемого листа
     * @param outputSystem система вывода информации
     * @return парадигматическая таблица
     */
    public static Table<Column> fromFile(String filePath, int sheet, OutputSystem outputSystem) {
        return fromFile(filePath, sheet, true, outputSystem, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet порядковый номер считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @return парадигматическая таблица
     */
    public static Table<Column> fromFile(String filePath, int sheet, boolean firstRowAsHeader) {
        return fromFile(filePath, sheet, firstRowAsHeader, OutputSystem.DEFAULT, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet порядковый номер считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param outputSystem система вывода информации
     * @return парадигматическая таблица
     */
    public static Table<Column> fromFile(String filePath, int sheet, boolean firstRowAsHeader, OutputSystem outputSystem) {
        return fromFile(filePath, sheet, firstRowAsHeader, outputSystem, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet порядковый номер считываемого листа
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromFile(String filePath, int sheet, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return fromFile(filePath, sheet, true, OutputSystem.DEFAULT, tableCreationRule, columnCreationRule, indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet порядковый номер считываемого листа
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromFile(String filePath, int sheet, OutputSystem outputSystem, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return fromFile(filePath, sheet, true, outputSystem, tableCreationRule, columnCreationRule, indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet порядковый номер считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromFile(String filePath, int sheet, boolean firstRowAsHeader, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return fromFile(filePath, sheet, firstRowAsHeader, OutputSystem.DEFAULT, tableCreationRule, columnCreationRule, indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet порядковый номер считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromFile(String filePath, int sheet, boolean firstRowAsHeader, OutputSystem outputSystem, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return tableCreationRule.create(
                fileToList(filePath, sheet, firstRowAsHeader, ",", outputSystem, columnCreationRule),
                outputSystem,
                tableCreationRule,
                columnCreationRule,
                indexCreationRule
        );
    }

    /**
     * Преобразование файла в список столбцов с данными.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet порядковый номер считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param delimiter разделитель колонок
     * @param outputSystem система вывода информации
     * @param columnCreationRule правило создания экземпляра столбца
     * @return парадигматическая колонка
     * @param <C> тип парадигматической колонки
     */
    private static <C extends Column> List<C> fileToList(String filePath, int sheet, boolean firstRowAsHeader, String delimiter, OutputSystem outputSystem, Column.CreationRule<C> columnCreationRule) {
        try {
            // Чтение входящего потока файла и извлечение магических чисел
            BufferedInputStream inputStream = new BufferedInputStream(new FileInputStream(filePath));
            FileMagic fileMagic = FileMagic.valueOf(inputStream);
            String fileType = Files.probeContentType(Paths.get(filePath));
            outputSystem.write("Table type: {}", fileType);

            // TODO: По-умному пока не получилось сделать...
            // Проверка на формат ODF
            if (fileType.equals("application/vnd.oasis.opendocument.spreadsheet")) {
                OdfSpreadsheetDocument document = OdfSpreadsheetDocument.loadDocument(inputStream);
                List<OdfTable> odfTables = document.getSpreadsheetTables();
                return readOdf(odfTables.get(Math.clamp(sheet - 1, 0, odfTables.size())), firstRowAsHeader, columnCreationRule);
            }

            // Проверка на формат CSV
            if (fileType.equals("text/csv")) {
                CSVFormat csvFormat = CSVFormat.DEFAULT.builder()
                        .setDelimiter(delimiter)
                        .setSkipHeaderRecord(false)
                        .build();
                return readCsv(csvFormat.parse(new FileReader(filePath)), firstRowAsHeader, columnCreationRule);
            }

            // Проверка других форматов
            return readExcel(switch (fileMagic) {
                case OLE2 -> {
                    HSSFWorkbook workbook = new HSSFWorkbook(inputStream);
                    HSSFSheet xlsSheet = workbook.getSheetAt(Math.clamp(sheet - 1, 0, workbook.getNumberOfSheets()));
                    yield xlsSheet.rowIterator();
                }
                case OOXML -> {
                    XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
                    XSSFSheet xlsxSheet = workbook.getSheetAt(Math.clamp(sheet - 1, 0, workbook.getNumberOfSheets()));
                    yield xlsxSheet.rowIterator();
                }
                case null, default -> null;
            }, firstRowAsHeader, columnCreationRule);
        } catch (Exception exception) {
            outputSystem.except(exception);
            return new ArrayList<>();
        }
    }

    /**
     * Чтение таблицы из файла.
     * @author Namespace Stedd
     * @param rowIterator итератор строки таблицы
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param columnCreationRule правило создания экземпляра столбца
     * @return список столбцов
     * @param <C> тип парадигматической колонки
     */
    private static <C extends Column> List<C> readExcel(Iterator<Row> rowIterator, boolean firstRowAsHeader, Column.CreationRule<C> columnCreationRule) {
        List<C> columns = new ArrayList<>();
        // Получение заголовка при его наличии
        if (firstRowAsHeader && rowIterator != null && rowIterator.hasNext()) {
            Row header = rowIterator.next();
            for (Cell cell : header) {
                columns.add(columnCreationRule.create(readCellValue(cell)));
            }
        }
        // Считывание оставшихся строк
        while (rowIterator != null && rowIterator.hasNext()) {
            // Получение итераторов
            Row row = rowIterator.next();
            Iterator<Cell> cellIterator = row.iterator();
            // Обновление списка столбцов при значении длины меньше текущей
            leadToColumnsLength(columns, row.getPhysicalNumberOfCells(), columnCreationRule);
            // Получение строчных данных
            boolean notNull = false;
            for (C column : columns) {
                Categorical cell = Categorical.of(cellIterator.hasNext() ? readCellValue(cellIterator.next()) : "");
                notNull |= cell.length() > 0;
                column.add(cell);
            }
            // Если в строке нет данных вообще, удаляем строку
            if (!notNull) {
                for (C column : columns) {
                    column.getData().removeLast();
                }
            }
        }
        // Возвращение столбцов
        return columns;
    }

    /**
     * Чтение значения из ячейки, завязанной на определённом типе данных.
     * @param cell ячейка таблицы
     * @return считанное строчное значение
     */
    private static String readCellValue(Cell cell) {
        return ExoString.parseString(switch (cell.getCellType()) {
            case STRING, ERROR -> cell.getStringCellValue();
            case NUMERIC -> cell.getNumericCellValue();
            case BOOLEAN -> cell.getBooleanCellValue();
            case FORMULA -> cell.getCellFormula();
            case BLANK, _NONE -> null;
        }, null);
    }



    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet название считываемого листа
     * @return парадигматическая таблица
     */
    public static Table<Column> fromFile(String filePath, String sheet) {
        return fromFile(filePath, sheet, true, OutputSystem.DEFAULT, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet название считываемого листа
     * @param outputSystem система вывода информации
     * @return парадигматическая таблица
     */
    public static Table<Column> fromFile(String filePath, String sheet, OutputSystem outputSystem) {
        return fromFile(filePath, sheet, true, outputSystem, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet название считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @return парадигматическая таблица
     */
    public static Table<Column> fromFile(String filePath, String sheet, boolean firstRowAsHeader) {
        return fromFile(filePath, sheet, firstRowAsHeader, OutputSystem.DEFAULT, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet название считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param outputSystem система вывода информации
     * @return парадигматическая таблица
     */
    public static Table<Column> fromFile(String filePath, String sheet, boolean firstRowAsHeader, OutputSystem outputSystem) {
        return fromFile(filePath, sheet, firstRowAsHeader, outputSystem, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet название считываемого листа
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromFile(String filePath, String sheet, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return fromFile(filePath, sheet, true, OutputSystem.DEFAULT, tableCreationRule, columnCreationRule, indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet название считываемого листа
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromFile(String filePath, String sheet, OutputSystem outputSystem, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return fromFile(filePath, sheet, true, outputSystem, tableCreationRule, columnCreationRule, indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet название считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromFile(String filePath, String sheet, boolean firstRowAsHeader, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return fromFile(filePath, sheet, firstRowAsHeader, OutputSystem.DEFAULT, tableCreationRule, columnCreationRule, indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet название считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromFile(String filePath, String sheet, boolean firstRowAsHeader, OutputSystem outputSystem, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return tableCreationRule.create(
                fileToList(filePath, sheet, firstRowAsHeader, ",", outputSystem, columnCreationRule),
                outputSystem,
                tableCreationRule,
                columnCreationRule,
                indexCreationRule
        );
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param sheet название считываемого листа
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param delimiter разделитель колонок
     * @param outputSystem система вывода информации
     * @param columnCreationRule правило создания экземпляра столбца
     * @return парадигматическая колонка
     * @param <C> тип парадигматической колонки
     */
    private static <C extends Column> List<C> fileToList(String filePath, String sheet, boolean firstRowAsHeader, String delimiter, OutputSystem outputSystem, Column.CreationRule<C> columnCreationRule) {
        try {
            // Чтение входящего потока файла и извлечение магических чисел
            BufferedInputStream inputStream = new BufferedInputStream(new FileInputStream(filePath));
            FileMagic fileMagic = FileMagic.valueOf(inputStream);
            String fileType = Files.probeContentType(Paths.get(filePath));
            outputSystem.write("Table type: {}", fileType);

            // TODO: По-умному пока не получилось сделать...
            // Проверка на формат ODF
            if (fileType.equals("application/vnd.oasis.opendocument.spreadsheet")) {
                OdfSpreadsheetDocument document = OdfSpreadsheetDocument.loadDocument(inputStream);
                return readOdf(document.getTableByName(sheet), firstRowAsHeader, columnCreationRule);
            }

            // Проверка на формат CSV
            if (fileType.equals("text/csv")) {
                CSVFormat csvFormat = CSVFormat.DEFAULT.builder()
                        .setDelimiter(delimiter)
                        .setSkipHeaderRecord(false)
                        .build();
                return readCsv(csvFormat.parse(new FileReader(filePath)), firstRowAsHeader, columnCreationRule);
            }

            // Проверка других форматов
            return readExcel(switch (fileMagic) {
                case OLE2 -> {
                    HSSFWorkbook workbook = new HSSFWorkbook(inputStream);
                    HSSFSheet xlsSheet = workbook.getSheet(sheet);
                    yield xlsSheet != null ? xlsSheet.rowIterator() : null;
                }
                case OOXML -> {
                    XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
                    XSSFSheet xlsxSheet = workbook.getSheet(sheet);
                    yield xlsxSheet != null ? xlsxSheet.rowIterator() : null;
                }
                case null, default -> null;
            }, firstRowAsHeader, columnCreationRule);
        } catch (Exception exception) {
            return new ArrayList<>();
        }
    }

    /**
     * Чтение таблицы из файла ODF.
     * @author Namespace Stedd
     * @param table лист ODF-таблицы
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param columnCreationRule правило создания экземпляра столбца
     * @return список столбцов
     * @param <C> тип парадигматической колонки
     */
    protected static <C extends Column> List<C> readOdf(OdfTable table, boolean firstRowAsHeader, Column.CreationRule<C> columnCreationRule) {
        // Создание списка колонок и проверка на существование таблицы
        List<C> columns = new ArrayList<>();
        if (table == null) {
            return columns;
        }
        int rowSize = table.getRowCount();
        // Получение заголовка при его наличии
        if (firstRowAsHeader && rowSize > 0) {
            OdfTableRow header = table.getRowByIndex(0);
            int columnSize = header.getCellCount();
            for (int j = 0; j < columnSize; j++) {
                String cell = header.getCellByIndex(j).getStringValue();
                if (!ExoString.notNullStatus(cell.trim())) {
                    cell = "№" + (j + 1);
                }
                columns.add(columnCreationRule.create(cell));
            }
        }
        // Считывание оставшихся строк
        for (int i = firstRowAsHeader ? 1 : 0; i < rowSize; i++) {
            // Получение строки
            OdfTableRow row = table.getRowByIndex(i);
            // Обновление списка столбцов при значении длины меньше текущей
            leadToColumnsLength(columns, row.getCellCount(), columnCreationRule);
            // Получение строчных данных
            boolean notNull = false;
            for (int j = 0; j < row.getCellCount(); j++) {
                Categorical cell = Categorical.of(row.getCellByIndex(j).getStringValue());
                notNull |= cell.length() > 0;
                columns.get(j).add(cell);
            }
            // Если в строке нет данных вообще, удаляем строку
            if (!notNull) {
                for (C column : columns) {
                    column.getData().removeLast();
                }
            }
        }
        // Возвращение списка колонок
        return columns;
    }



    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param delimiter разделитель колонок
     * @return парадигматическая таблица
     */
    public static Table<Column> fromFile(String filePath, boolean firstRowAsHeader, String delimiter) {
        return fromFile(filePath, firstRowAsHeader, delimiter, OutputSystem.DEFAULT, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param delimiter разделитель колонок
     * @param outputSystem система вывода информации
     * @return парадигматическая таблица
     */
    public static Table<Column> fromFile(String filePath, boolean firstRowAsHeader, String delimiter, OutputSystem outputSystem) {
        return fromFile(filePath, firstRowAsHeader, delimiter, outputSystem, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param delimiter разделитель колонок
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromFile(String filePath, boolean firstRowAsHeader, String delimiter, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return fromFile(filePath, firstRowAsHeader, delimiter, OutputSystem.DEFAULT, tableCreationRule, columnCreationRule, indexCreationRule);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param filePath путь до файла
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param delimiter разделитель колонок
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromFile(String filePath, boolean firstRowAsHeader, String delimiter, OutputSystem outputSystem, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        return tableCreationRule.create(
                fileToList(filePath, 1, firstRowAsHeader, delimiter, outputSystem, columnCreationRule),
                outputSystem,
                tableCreationRule,
                columnCreationRule,
                indexCreationRule
        );
    }

    /**
     * Чтение таблицы из файла CSV.
     * @author Namespace Stedd
     * @param rowIterable итератор строки таблицы
     * @param firstRowAsHeader необходимость преобразование первой строки в заголовок
     * @param columnCreationRule правило создания экземпляра столбца
     * @return список столбцов
     * @param <C> тип парадигматической колонки
     */
    private static <C extends Column> List<C> readCsv(Iterable<CSVRecord> rowIterable, boolean firstRowAsHeader, Column.CreationRule<C> columnCreationRule) {
        List<C> columns = new ArrayList<>();
        // Получение итератора и проверка заголовка
        Iterator<CSVRecord> rowIterator = rowIterable.iterator();
        if (firstRowAsHeader && rowIterator.hasNext()) {
            CSVRecord header = rowIterator.next();
            for (String string : header) {
                columns.add(columnCreationRule.create(string));
            }
        }
        // Считывание оставшихся строк
        while (rowIterator.hasNext()) {
            // Получение итераторов
            CSVRecord row = rowIterator.next();
            Iterator<String> cellIterator = row.iterator();
            // Обновление списка столбцов при значении длины меньше текущей
            leadToColumnsLength(columns, row.size(), columnCreationRule);
            // Получение строчных данных
            boolean notNull = false;
            for (C column : columns) {
                Categorical cell = Categorical.of(cellIterator.hasNext() ? cellIterator.next() : "");
                notNull |= cell.length() > 0;
                column.add(cell);
            }
            // Если в строке нет данных вообще, удаляем строку
            if (!notNull) {
                for (C column : columns) {
                    column.getData().removeLast();
                }
            }
        }
        // Возвращение списка колонок
        return columns;
    }



    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param columns список колонок
     * @param rows список строк
     * @return парадигматическая таблица
     */
    public static Table<Column> fromRows(List<Column> columns, DataRow... rows) {
        return fromRows(
                getIndexes(rows.length, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE),
                columns,
                OutputSystem.DEFAULT,
                TABLE_CREATION_RULE,
                COLUMN_CREATION_RULE,
                STANDARD_INDEX_CREATION_RULE,
                rows
        );
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param indexes индексы таблицы
     * @param columns список колонок
     * @param rows список строк
     * @return парадигматическая таблица
     */
    public static Table<Column> fromRows(Column indexes, List<Column> columns, DataRow... rows) {
        return fromRows(indexes, columns, OutputSystem.DEFAULT, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE, rows);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param columns список колонок
     * @param outputSystem система вывода информации
     * @param rows список строк
     * @return парадигматическая таблица
     */
    public static Table<Column> fromRows(List<Column> columns, OutputSystem outputSystem, DataRow... rows) {
        return fromRows(
                getIndexes(rows.length, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE),
                columns,
                outputSystem,
                TABLE_CREATION_RULE,
                COLUMN_CREATION_RULE,
                STANDARD_INDEX_CREATION_RULE,
                rows
        );
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param indexes индексы таблицы
     * @param columns список колонок
     * @param outputSystem система вывода информации
     * @param rows список строк
     * @return парадигматическая таблица
     */
    public static Table<Column> fromRows(Column indexes, List<Column> columns, OutputSystem outputSystem, DataRow... rows) {
        return fromRows(indexes, columns, outputSystem, TABLE_CREATION_RULE, COLUMN_CREATION_RULE, STANDARD_INDEX_CREATION_RULE, rows);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param columns список столбцов
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @param rows список строк
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromRows(List<C> columns, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule, DataRow... rows) {
        return fromRows(
                getIndexes(rows.length, columnCreationRule, indexCreationRule),
                columns,
                OutputSystem.DEFAULT,
                tableCreationRule,
                columnCreationRule,
                indexCreationRule,
                rows
        );
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param indexes индексы таблицы
     * @param columns список столбцов
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @param rows список строк
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromRows(C indexes, List<C> columns, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule, DataRow... rows) {
        return fromRows(indexes, columns, OutputSystem.DEFAULT, tableCreationRule, columnCreationRule, indexCreationRule, rows);
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param columns список столбцов
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @param rows список строк
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromRows(List<C> columns, OutputSystem outputSystem, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule, DataRow... rows) {
        return fromRows(
                getIndexes(rows.length, columnCreationRule, indexCreationRule),
                columns,
                outputSystem,
                tableCreationRule,
                columnCreationRule,
                indexCreationRule,
                rows
        );
    }

    /**
     * Создание парадигматической таблицы.
     * @author Namespace Stedd
     * @param indexes индексы таблицы
     * @param columns список столбцов
     * @param outputSystem система вывода информации
     * @param tableCreationRule правило создания экземпляра таблицы
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правило создания индекса таблицы
     * @param rows список строк
     * @return парадигматическая таблица
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public static <C extends Column, T extends Table<C>> T fromRows(C indexes, List<C> columns, OutputSystem outputSystem, CreationRule<C, T> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule, DataRow... rows) {
        return tableCreationRule.create(indexes, mergeColumnsAndRows(columns, rows), outputSystem, tableCreationRule, columnCreationRule, indexCreationRule);
    }



    /**
     * Получение индексов таблицы.
     * @author Namespace Stedd
     * @param rowsLength количество строк
     * @param columnCreationRule правило создания экземпляра столбца
     * @param indexCreationRule правила создания индекса таблицы
     * @return индекс таблицы
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column> C getIndexes(int rowsLength, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
        C indexes = columnCreationRule.create("");
        for (int i = 1; i <= rowsLength; i++) {
            indexes.add(Categorical.of(indexCreationRule.indexOf(i)));
        }
        return indexes;
    }

    /**
     * Приведение индексов таблицы к количеству строк.
     * @author Namespace Stedd
     * @param indexes индексы таблицы
     * @param rowsCount количество строк таблицы
     * @param indexCreationRule правило создания индекса таблицы
     * @return приведённые индексы
     * @param <C> тип парадигматической колонки
     */
    private static <C extends Column> C leadIndexesToRowCount(C indexes, int rowsCount, IndexCreationRule indexCreationRule) {
        if (indexes == null) return null;
        while (indexes.getData().size() > rowsCount) {
            indexes.getData().removeLast();
        }
        while (indexes.getData().size() < rowsCount) {
            indexes.add(Categorical.of(indexCreationRule.indexOf(indexes.getData().size() + 1)));
        }
        return indexes;
    }

    /**
     * Получение столбца индексов таблицы.
     * @author Namespace Stedd
     * @return столбец индексов таблицы
     */
    public C getIndexes() {
        return this.indexes;
    }

    /**
     * Создание столбца индексов таблицы.
     * @author Namespace Stedd
     * @return столбец индексов таблицы
     */
    public C createIndexes() {
//        return getDefaultIndexes(this.totalRowsCount(), this.columnCreationRule);
        return getIndexes(this.getRowCount(), this.columnCreationRule, this.indexCreationRule);
    }

    /**
     * Обновление столбца индексов таблицы.
     * @author Namespace Stedd
     * @param indexes новый столбец индексов таблицы
     */
    public void setIndexes(C indexes) {
        this.setIndexes(indexes, this.indexCreationRule);
    }

    /**
     * Обновление столбца индексов таблицы.
     * @author Namespace Stedd
     * @param indexes новый столбец индексов таблицы
     * @param indexCreationRule правило создания индекса таблицы
     */
    public void setIndexes(C indexes, IndexCreationRule indexCreationRule) {
        if (indexCreationRule != null)
            this.indexCreationRule = indexCreationRule;
        this.indexes = leadIndexesToRowCount(indexes, this.getRowCount(), this.indexCreationRule);
    }

    /**
     * Обновление индексов.
     * @author Namespace Stedd
     */
    public void updateIndexes() {
        this.indexes = leadIndexesToRowCount(this.indexes, this.getRowCount(), this.indexCreationRule);
    }

    /**
     * Удаление индексов.
     * @author Namespace Stedd
     */
    public void deleteIndexes() {
        this.indexes = null;
    }

    /**
     * Получение индекса строки по именованному индексу.
     * @author Namespace Stedd
     * @param indexes именованные индексы
     * @param index именованный индекс
     * @return индекс строки
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column> int getIndexOfNamedIndex(C indexes, String index) {
        for (int i = 0; indexes != null && i < indexes.getData().size(); i++) {
            if (indexes.getData().get(i).value().equals(index)) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Получение индекса строки по именованному индексу.
     * @author Namespace Stedd
     * @param index именованный индекс
     * @return индекс строки
     */
    public int getIndexOfNamedIndex(String index) {
        return getIndexOfNamedIndex(this.indexes, index);
    }



    /**
     * Объединение данных столбцов и строк.
     * @author Namespace Stedd
     * @param columns список столбцов
     * @param rows список строк
     * @return объединённые столбцы и строки
     * @param <C> тип парадигматической колонки
     */
    private static <C extends Column> List<C> mergeColumnsAndRows(List<C> columns, DataRow... rows) {
        for (C column : columns) {
            column.clearData();
        }
        for (DataRow row : rows) {
            for (C column : columns) {
                column.add(Categorical.of(row.getInfo(column)));
            }
        }
        return columns;
    }

    /**
     * Получение списка колонок таблицы.
     * @author Namespace Stedd
     * @return список колонок таблицы
     */
    public List<C> getColumns() {
        return this.columns;
    }

    /**
     * Получение списка указанных столбцов таблицы.
     * @author Namespace Stedd
     * @param names список названий столбцов
     * @return выбранный список столбцов таблицы
     */
    public List<C> getColumns(String... names) {
        List<C> columns = new ArrayList<>();
        for (String name : names) {
            C column = this.getColumn(name);
            if (column != null)
                columns.add(column);
        }
        return columns;
    }

    /**
     * Получение списка указанных столбцов таблицы.
     * @author Namespace Stedd
     * @param indexes индексы столбцов
     * @return выбранный список столбцов таблицы
     */
    public List<C> getColumns(int... indexes) {
        List<C> columns = new ArrayList<>();
        for (int index : indexes) {
            C column = this.getColumn(index);
            if (column != null)
                columns.add(column);
        }
        return columns;
    }

    /**
     * Получение столбца по названию.
     * @author Namespace Stedd
     * @param name название столбца
     * @return найденный столбец
     */
    public C getColumn(String name) {
        return this.getColumn(name, null);
    }

    /**
     * Получение столбца по названию.
     * @author Namespace Stedd
     * @param name название столбца
     * @param ifNotFound столбец, если не был найден по названию
     * @return найденный столбец
     */
    public C getColumn(String name, C ifNotFound) {
        for (C column : this.columns) {
            if (column.name.equals(name)) {
                return column;
            }
        }
        return ifNotFound;
    }

    /**
     * Получение столбца по индексу.
     * @author Namespace Stedd
     * @param index индекс столбца
     * @return найденный столбец
     */
    public C getColumn(int index) {
        return this.getColumn(index, null);
    }

    /**
     * Получение столбца по индексу.
     * @author Namespace Stedd
     * @param index индекс столбца
     * @param ifNotFound столбец, если не был найден по индексу
     * @return найденный столбец
     */
    public C getColumn(int index, C ifNotFound) {
        if (index < 0 || this.columns.size() - 1 < index)
            return ifNotFound;
        else
            return this.columns.get(index);
    }

    /**
     * Добавление новых столбцов.
     * @author Namespace Stedd
     * @param columns список новых столбцов
     */
    @SafeVarargs
    public final void addColumns(C... columns) {
        this.columns.addAll(List.of(columns));
        this.alignRows();
        this.updateIndexes();
    }

    /**
     * Удаление выбранных столбцов.
     * @author Namespace Stedd
     * @param columns столбцы на удаление
     */
    @SafeVarargs
    public final void deleteColumns(C... columns) {
        for (C column : columns) {
            this.columns.remove(column);
        }
    }

    /**
     * Удаление выбранных столбцов.
     * @author Namespace Stedd
     * @param names названия столбцов
     */
    public final void deleteColumns(String... names) {
        for (String name : names) {
            this.columns.remove(this.getColumn(name, this.columnCreationRule.create("")));
        }
    }

    /**
     * Удаление выбранных столбцов.
     * @author Namespace Stedd
     * @param indexes индексы столбцов
     */
    public final void deleteColumns(int... indexes) {
        Arrays.sort(indexes);
        for (int i = indexes.length - 1; 0 <= i; i--) {
            this.columns.remove(indexes[i]);
        }
    }

    /**
     * Удаление столбцов.
     * @author Namespace Stedd
     */
    public void deleteColumns() {
        this.columns.clear();
    }

    /**
     * Получение индекса столбца по его названию.
     * @author Namespace Stedd
     * @param columns список столбцов
     * @param column название столбца
     * @return индекс столбца
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column> int getIndexOfColumn(List<C> columns, String column) {
        for (int j = 0; j < columns.size(); j++) {
            if (columns.get(j).getName().equals(column)) {
                return j;
            }
        }
        return -1;
    }

    /**
     * Получение индекса столбца по его названию.
     * @author Namespace Stedd
     * @param column название столбца
     * @return индекс столбца
     */
    public int getIndexOfColumn(String column) {
        return getIndexOfColumn(this.columns, column);
    }



    /**
     * Получение строки по индексу.
     * @author Namespace Stedd
     * @param index индекс строки
     * @return строка
     */
    public Map<String, Data> getRow(int index) {
        Map<String, Data> row = new HashMap<>();
        if (this.columns == null || this.columns.isEmpty()) {
            return row;
        }
        // TODO: return EMPTY or CYCLED>/
        index = Math.clamp(index, 0, this.columns.getFirst().getData().size() - 1);
        for (C column : this.columns) {
            row.put(column.getName(), column.getCell(index));
        }
        return row;
    }

    /**
     * Получение строки по индексу.
     * @author Namespace Stedd
     * @param index именованный индекс
     * @return строка
     */
    public Map<String, Data> getRow(String index) {
        return this.getRow(this.getIndexOfNamedIndex(index));
    }

    /**
     * Добавление строки.
     * @author Namespace Stedd
     * @param row элементы строки
     */
    public void addRow(Object... row) {
        for (int i = 0; i < this.columns.size(); i++) {
            C column = this.columns.get(i);
            column.add(Categorical.of(i < row.length ? row[i] : ""));
            column.updateType();
        }
        this.updateIndexes();
    }

    /**
     * Добавление строки.
     * @author Namespace Stedd
     * @param row элементы строки
     */
    public void addRow(Data... row) {
        for (int i = 0; i < this.columns.size(); i++) {
            C column = this.columns.get(i);
            column.add(i < row.length ? row[i] : Categorical.of(""));
            column.updateType();
        }
        this.updateIndexes();
    }

    /**
     * Удаление строк по индексам.
     * @author Namespace Stedd
     * @param indexes индексы строк
     */
    public void deleteRows(int... indexes) {
        Arrays.sort(indexes);
        for (int i = indexes.length - 1; 0 <= i; i--) {
            int index = indexes[i];
            for (int j = 0; 0 <= index && index < this.getRowCount() && j < this.columns.size(); j++) {
                C column = this.columns.get(j);
                column.delete(index);
                column.updateType();
            }
        }
        this.updateIndexes();
    }

    /**
     * Удаление строк по индексу.
     * @author Namespace Stedd
     * @param indexes индексы строк
     */
    public void deleteRows(String... indexes) {
        int[] intIndexes = new int[indexes.length];
        for (int i = 0; i < indexes.length; i++)
            intIndexes[i] = this.getIndexOfNamedIndex(indexes[i]);
        this.deleteRows(intIndexes);
    }

    /**
     * Выравнивание количества строк.
     * @author Namespace Stedd
     */
    private void alignRows() {
        int rowCount = this.getRowCount();
        for (Column column : this.columns) {
            for (int i = column.length(); i < rowCount; i++) {
                column.add(Categorical.of(""));
            }
        }
    }

    /**
     * Получение количества строк в таблице.
     * @author Namespace Stedd
     * @param columns перечисление столбцов
     * @return количество строк в таблице
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column> int getRowCount(List<C> columns) {
        // Начальная единица – название колонки
        int rows = 0;
        for (C column : columns) {
            rows = Math.max(rows, column.length());
        }
        return rows;
    }

    /**
     * Получение количества строк в таблице.
     * @author Namespace Stedd
     * @param columns перечисление столбцов
     * @return количество строк в таблице
     * @param <C> тип парадигматической колонки
     */
    @SafeVarargs
    public static <C extends Column> int getRowCount(C... columns) {
        return getRowCount(ExoCollection.toList(columns));
    }

    /**
     * Получение количества строк в таблице.
     * @author Namespace Stedd
     * @return количество строк таблицы
     */
    public int getRowCount() {
        return getRowCount(this.columns);
    }

    /**
     * Получение преобразованной с учётом ограничений строки.
     * @author Namespace Stedd
     * @param index индекс строки, для заголовка – отрицательное число
     * @return перенесённая строка
     */
    private String getBrokenRow(int index) {
        return this.getBrokenRow(index, true);
    }

    /**
     * Получение преобразованной с учётом ограничений строки.
     * @author Namespace Stedd
     * @param index индекс строки, для заголовка – отрицательное число
     * @param withIndexes необходимость включать индексы
     * @return перенесённая строка
     */
    private String getBrokenRow(int index, boolean withIndexes) {
        StringBuilder rowData = new StringBuilder();
        int rows = this.getCountOfBrokenRow(index, withIndexes);
        StringBuilder[] ceilRows = new StringBuilder[rows];
        for (int j = 0; j < ceilRows.length; j++) {
            ceilRows[j] = new StringBuilder("|");
        }
        String[] indexDataRows = this.indexes != null ? this.indexes.getData(index, rows) : ExoCollection.leadToLength(rows, "");
        if (indexDataRows.length == 0) {
            indexDataRows = new String[]{""};
        }
        for (int j = 0; this.indexes != null && 0 < ceilRows.length && j < indexDataRows.length; j++) {
            String indexRowData = indexDataRows[j];
            String indexRow = withIndexes ? " " + indexRowData + " ".repeat(Math.max(0, this.indexes.maxWidth() - indexRowData.length())) + " |" : "";
            ceilRows[j].append(indexRow);
        }
        for (C column : this.columns) {
            int maxWidth = column.maxWidth();
            String[] ceilDataRows = column.getData(index, rows);
            for (int j = 0; j < ceilDataRows.length; j++) {
                String ceilRow = ceilDataRows[j];
                // TODO: Align>
                ceilRows[j].append(" ")
                        .append(ceilRow)
                        .repeat(" ", Math.max(0, maxWidth - ceilRow.length()))
                        .append(" |");
            }
            for (int j = ceilDataRows.length; j < rows; j++) {
                ceilRows[j].append(" ").repeat(" ", maxWidth).append(" |");
            }
        }
        for (StringBuilder row : ceilRows) {
            rowData.append('\n').append(row);
        }
        return rowData.toString();
    }

    /**
     * Получение преобразованной с учётом ограничений строки.
     * @author Namespace Stedd
     * @param index индекс строки, для заголовка – отрицательное число
     * @param appendableIfNotEmpty добавляемая строка при непустотности перенесённой
     * @return перенесённая строка
     */
    private String getBrokenRow(int index, String appendableIfNotEmpty) {
        return this.getBrokenRow(index, true, appendableIfNotEmpty);
    }

    /**
     * Получение преобразованной с учётом ограничений строки.
     * @author Namespace Stedd
     * @param index индекс строки, для заголовка – отрицательное число
     * @param withIndexes необходимость включать индексы
     * @param appendableIfNotEmpty добавляемая строка при непустотности перенесённой
     * @return перенесённая строка
     */
    private String getBrokenRow(int index, boolean withIndexes, String appendableIfNotEmpty) {
        String brokenRow = this.getBrokenRow(index, withIndexes);
        return brokenRow + (ExoString.notNullStatus(brokenRow) ? appendableIfNotEmpty : "");
    }

    /**
     * Получение количества перенесённых строк в определённой строке.
     * @author Namespace Stedd
     * @param index индекс строки, для заголовка – отрицательное число
     * @param columns перечисление столбцов
     * @return количество перенесённых строк в определённой строке
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column> int getCountOfBrokenRow(int index, List<C> columns) {
        int rows = 0;
        for (C column : columns) {
            rows = Math.max(rows, column.getCountOfBrokenRow(index));
        }
        return rows;
    }

    /**
     * Получение количества перенесённых строк в определённой строке.
     * @author Namespace Stedd
     * @param index индекс строки, для заголовка – отрицательное число
     * @param columns перечисление столбцов
     * @return количество перенесённых строк в определённой строке
     * @param <C> тип парадигматической колонки
     */
    @SafeVarargs
    public static <C extends Column> int getCountOfBrokenRow(int index, C... columns) {
        return getCountOfBrokenRow(index, ExoCollection.toList(columns));
    }

    /**
     * Получение количества перенесённых строк в определённой строке.
     * @author Namespace Stedd
     * @param index индекс строки, для заголовка – отрицательное число
     * @return количество перенесённых строк в определённой строке
     */
    public int getCountOfBrokenRow(int index) {
        return this.getCountOfBrokenRow(index, true);
    }

    /**
     * Получение количества перенесённых строк в определённой строке.
     * @author Namespace Stedd
     * @param index индекс строки, для заголовка – отрицательное число
     * @param withIndexes необходимость включать индексы
     * @return количество перенесённых строк в определённой строке
     */
    public int getCountOfBrokenRow(int index, boolean withIndexes) {
        List<C> dataRow = new ArrayList<>(withIndexes && this.indexes != null ? List.of(this.indexes) : List.of());
        dataRow.addAll(this.columns);
        return getCountOfBrokenRow(index, dataRow);
    }



    /**
     * Получение списка индексов строк.
     * @author Namespace Stedd
     * @return список индексов строк
     */
    public List<String> getIndexesAxis() {
        List<String> indexes = new ArrayList<>();
        for (Data index : this.indexes.getData()) {
            indexes.add(index.value());
        }
        return indexes;
    }

    /**
     * Получение списка индексов строк.
     * @author Namespace Stedd
     * @return список индексов строк
     */
    public List<String> getColumnsAxis() {
        List<String> columns = new ArrayList<>();
        for (C column : this.columns) {
            columns.add(column.getName());
        }
        return columns;
    }

    /**
     * Получение осей таблицы.
     * @author Namespace Stedd
     * @return оси таблицы
     */
    public Axis.Vector axes() {
        return Axis.Vector.of(this.getColumnsAxis(), this.getIndexesAxis());
    }

    /**
     * Получение оси таблицы.
     * @author Namespace Stedd
     * @param axis тип оси таблицы
     * @return ось таблицы
     */
    public List<String> axis(Axis axis) {
        return switch (axis) {
            case Column -> this.getColumnsAxis();
            case Index -> this.getIndexesAxis();
        };
    }



    /**
     * Получение ячейки таблицы по индексам строки колонки.
     * @author Namespace Stedd
     * @param index индекс строки
     * @param column индекс колонки
     * @return ячейка таблицы
     */
    public Data at(int index, int column) {
        return this.at(index, column, Data.EMPTY);
    }

    /**
     * Получение ячейки таблицы по индексам строки колонки.
     * @author Namespace Stedd
     * @param index индекс строки
     * @param column индекс колонки
     * @param ifNull ячейка таблицы при пустой найденной
     * @return ячейка таблицы
     */
    public Data at(int index, int column, Data ifNull) {
        if (this.indexes == null) {
            return ifNull;
        }
        index = Math.clamp(index, 0, this.indexes.getData().size() - 1);
        column = Math.clamp(column, 0, this.columns.size() - 1);
        return this.columns.get(column).getData().get(index);
    }

    /**
     * Получение ячейки таблицы по индексу строки и названию колонки.
     * @author Namespace Stedd
     * @param index индекс строки
     * @param column название колонки
     * @return ячейка таблицы
     */
    public Data at(int index, String column) {
        return this.at(index, column, Data.EMPTY);
    }

    /**
     * Получение ячейки таблицы по индексу строки и названию колонки.
     * @author Namespace Stedd
     * @param index индекс строки
     * @param column название колонки
     * @param ifNull ячейка таблицы при пустой найденной
     * @return ячейка таблицы
     */
    public Data at(int index, String column, Data ifNull) {
        return this.at(index, this.getIndexOfColumn(column), ifNull);
    }

    /**
     * Получение ячейки таблицы по именованному индексу и индексу колонки.
     * @author Namespace Stedd
     * @param index именованный индекс
     * @param column индекс колонки
     * @return ячейка таблицы
     */
    public Data at(String index, int column) {
        return this.at(index, column, Data.EMPTY);
    }

    /**
     * Получение ячейки таблицы по именованному индексу и индексу колонки.
     * @author Namespace Stedd
     * @param index именованный индекс
     * @param column индекс колонки
     * @param ifNull ячейка таблицы при пустой найденной
     * @return ячейка таблицы
     */
    public Data at(String index, int column, Data ifNull) {
        return this.at(this.getIndexOfNamedIndex(index), column, ifNull);
    }

    /**
     * Получение ячейки таблицы по именованному индексу и названию колонки.
     * @author Namespace Stedd
     * @param index именованный индекс
     * @param column название колонки
     * @return ячейка таблицы
     */
    public Data at(String index, String column) {
        return this.at(index, column, Data.EMPTY);
    }

    /**
     * Получение ячейки таблицы по именованному индексу и названию колонки.
     * @author Namespace Stedd
     * @param index именованный индекс
     * @param column название колонки
     * @param ifNull ячейка таблицы при пустой найденной
     * @return ячейка таблицы
     */
    public Data at(String index, String column, Data ifNull) {
        return this.at(this.getIndexOfNamedIndex(index), this.getIndexOfColumn(column), ifNull);
    }



    /**
     * Преобразование таблицы в строку.
     * @author Namespace Stedd
     * @return строчная таблица
     */
    @Override
    public String toString() {
        // Получение ширины таблицы и количества строк в столбце
        // Изначальное 1 равно левой границе
        int width = 1;   // , columnRowsLength = 0;
        if (this.indexes != null) {
            width += this.indexes.maxWidth() + 3;
        }
        for (C column : this.columns) {
            // TODO: Учесть переносы имён столбцов!
            width += column.maxWidth() + 3;
        }
        System.out.println("Ширина таблицы: " + width);

        // Формирование верхней части заголовка
        StringBuilder table = new StringBuilder("—".repeat(width));

        // Формирование заголовка
        table.append(this.getBrokenRow(-1, this.indexes != null, '\n' + "—".repeat(width)));

        // Формирование оставшихся данных
        for (int i = 0; i < this.getRowCount(); i++) {
            table.append(this.getBrokenRow(i, this.indexes != null, '\n' + "—".repeat(width)));
        }

        // Возвращение таблицы
        return table.toString();
    }



    /**
     * Создание копии таблицы.
     * @author Namespace Stedd
     * @return копия этой таблицы
     * @param <T> тип парадигматической таблицы
     */
    public <T extends Table<C>> T copy() {
        List<C> columns = new ArrayList<>();
        for (C column : this.columns) {
            columns.add(column.copy());
        }
        // noinspection unchecked
        return (T) this.tableCreationRule.create(this.indexes.copy(), columns, this.outputSystem, this.tableCreationRule, this.columnCreationRule, this.indexCreationRule);
    }

    /**
     * Транспонирование матрицы-таблицы.
     * @author Namespace Stedd
     * @return новая транспонированная таблица
     * @param <T> тип парадигматической таблицы
     */
    public <T extends Table<C>> T transpose() {
        // TODO: А можем не терять ограничения? Вроде нет...
        List<C> transposedColumns = new ArrayList<>();
        C indexes = this.indexes != null ? this.indexes :
                !this.columns.isEmpty() ? this.columns.getFirst() :
                        this.columnCreationRule.create("");
        List<C> columns = new ArrayList<>(List.copyOf(this.columns));
        if (this.indexes == null)
            columns.removeFirst();
        for (Data index : indexes.getData()) {
            transposedColumns.add(this.columnCreationRule.create(index.value()));
        }
        C transposedIndexes = this.columnCreationRule.create(indexes.name);
        for (C column : columns) {
            transposedIndexes.add(column.getCell(-1));
            List<Data> oldColumn = column.getData();
            for (int j = 0; j < transposedColumns.size(); j++) {
                C newColumn = transposedColumns.get(j);
                newColumn.add(oldColumn.get(j));
            }
        }
        // noinspection unchecked
        return (T) this.tableCreationRule.create(transposedIndexes, transposedColumns, this.outputSystem, tableCreationRule, this.columnCreationRule, this.indexCreationRule);
    }

    /**
     * Получение типов данных столбцов в виде таблицы.
     * @author Namespace Stedd
     * @return типы данных столбцов в виде таблицы
     * @param <T> тип парадигматической таблицы
     */
    public <T extends Table<C>> T datatypes() {
        T table = this.transpose();
        table.columns.clear();
        C datatypes = this.columnCreationRule.create("Type");
        for (C column : this.columns) {
            // TODO: Реальный тип данных
            datatypes.add(Record.of(column.getType().name()));
        }
        table.columns.add(datatypes);
        return table;
    }



    /**
     * Правило создания экземпляра парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param <C> тип парадигматической колонки
     * @param <T> тип парадигматической таблицы
     */
    public interface CreationRule<C extends Column, T extends Table<C>> {

        /**
         * Создание экземпляра парадигматической таблицы.
         * @author Namespace Stedd
         * @param columns список столбцов таблицы
         * @param indexes индексы таблицы
         * @param outputSystem система вывода информации
         * @param tableCreationRule правило создания экземпляра таблицы
         * @param columnCreationRule правило создания экземпляра столбца
         * @param indexCreationRule правило создания индекса таблицы
         * @return экземпляр парадигматической таблицы
         */
        T create(C indexes, List<C> columns, OutputSystem outputSystem, CreationRule<C, ? extends Table<C>> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule);

        /**
         * Создание экземпляра парадигматической таблицы.
         * @author Namespace Stedd
         * @param columns список столбцов таблицы
         * @param indexes индексы таблицы
         * @param outputSystem система вывода информации
         * @param tableCreationRule правило создания экземпляра таблицы
         * @param columnCreationRule правило создания экземпляра столбца
         * @return экземпляр парадигматической таблицы
         */
        default T create(C indexes, List<C> columns, OutputSystem outputSystem, CreationRule<C, ? extends Table<C>> tableCreationRule, Column.CreationRule<C> columnCreationRule) {
            return this.create(indexes, columns, outputSystem, tableCreationRule, columnCreationRule, STANDARD_INDEX_CREATION_RULE);
        }

        /**
         * Создание экземпляра парадигматической таблицы.
         * @author Namespace Stedd
         * @param columns список столбцов таблицы
         * @param outputSystem система вывода информации
         * @param tableCreationRule правило создания экземпляра таблицы
         * @param columnCreationRule правило создания экземпляра столбца
         * @param indexCreationRule правило создания индекса таблицы
         * @return экземпляр парадигматической таблицы
         */
        default T create(List<C> columns, OutputSystem outputSystem, CreationRule<C, ? extends Table<C>> tableCreationRule, Column.CreationRule<C> columnCreationRule, IndexCreationRule indexCreationRule) {
            T table = this.create(null, columns, outputSystem, tableCreationRule, columnCreationRule, indexCreationRule);
            table.indexes = table.createIndexes();
            return table;
        }

        /**
         * Создание экземпляра парадигматической таблицы.
         * @author Namespace Stedd
         * @param columns список столбцов таблицы
         * @param outputSystem система вывода информации
         * @param tableCreationRule правило создания экземпляра таблицы
         * @param columnCreationRule правило создания экземпляра столбца
         * @return экземпляр парадигматической таблицы
         */
        default T create(List<C> columns, OutputSystem outputSystem, CreationRule<C, ? extends Table<C>> tableCreationRule, Column.CreationRule<C> columnCreationRule) {
            return this.create(columns, outputSystem, tableCreationRule, columnCreationRule, STANDARD_INDEX_CREATION_RULE);
        }

    }

    /**
     * Стандартное правило создания парадигматической таблицы.
     */
    public static final CreationRule<Column, Table<Column>> TABLE_CREATION_RULE = Table::new;



    /**
     * Правило создания индекса таблицы.
     * @author Namespace Stedd
     */
    public interface IndexCreationRule {

        /**
         * Получение индекса по порядковому номеру строки.
         * @author Namespace Stedd
         * @param sequenceNumber порядковый номер строки
         * @return индекс строки
         */
        Object indexOf(int sequenceNumber);

    }

    /**
     * Стандартное правило создания индекса таблицы.
     */
    public static final IndexCreationRule STANDARD_INDEX_CREATION_RULE = (sequenceNumber -> sequenceNumber - 1);



    /**
     * Создание Конструктора парадигматической таблицы.
     * @author Namespace Stedd
     * @param columns список столбцов
     * @return Конструктор
     * @param <C> тип парадигматической колонки
     */
    @SafeVarargs
    public static <C extends Column, T extends Table<C>> Builder<C, T> newBuilder(C... columns) {
        return new Builder<>(columns);
    }

    /**
     * Создание Конструктора парадигматической таблицы.
     * @author Namespace Stedd
     * @param columns список столбцов
     * @return Конструктор
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column, T extends Table<C>> Builder<C, T> newBuilder(List<C> columns) {
        return new Builder<>(columns);
    }

    /**
     * Конструктор парадигматической таблицы.
     * @author Namespace Stedd
     * @param <C> тип парадигматической колонки
     */
    public static class Builder<C extends Column, T extends Table<C>> {

        /**
         * Подписи индексов.
         */
        private C indexes;

        /**
         * Список колонок таблицы.
         */
        private final List<C> columns;

        /**
         * Система вывода информации.
         */
        private OutputSystem outputSystem;

        /**
         * Правило создания экземпляра таблицы.
         */
        private CreationRule<C, T> tableCreationRule;

        /**
         * Правило создания экземпляра столбца.
         */
        private Column.CreationRule<C> columnCreationRule;

        /**
         * Правило создания индекса таблицы.
         */
        private IndexCreationRule indexCreationRule;

        /**
         * Создание Конструктора парадигматической таблицы.
         * @author Namespace Stedd
         * @param columns список столбцов
         */
        @SafeVarargs
        public Builder(C... columns) {
            this.columns = ExoCollection.toList(columns);
            this.outputSystem = OutputSystem.DEFAULT;
            // noinspection unchecked
            this.tableCreationRule = (CreationRule<C, T>) TABLE_CREATION_RULE;
            // noinspection unchecked
            this.columnCreationRule = (Column.CreationRule<C>) COLUMN_CREATION_RULE;
            this.indexCreationRule = STANDARD_INDEX_CREATION_RULE;
            this.indexes = getIndexes(getRowCount(this.columns), this.columnCreationRule, this.indexCreationRule);
        }

        /**
         * Создание Конструктора парадигматической таблицы.
         * @author Namespace Stedd
         * @param columns список столбцов
         */
        public Builder(List<C> columns) {
            this.columns = columns;
            this.outputSystem = OutputSystem.DEFAULT;
            // noinspection unchecked
            this.tableCreationRule = (CreationRule<C, T>) TABLE_CREATION_RULE;
            // noinspection unchecked
            this.columnCreationRule = (Column.CreationRule<C>) COLUMN_CREATION_RULE;
            this.indexCreationRule = STANDARD_INDEX_CREATION_RULE;
            this.indexes = getIndexes(getRowCount(this.columns), this.columnCreationRule, this.indexCreationRule);
        }

        /**
         * Обновление индексов.
         * @author Namespace Stedd
         */
        private void updateIndexes() {
            this.indexes = leadIndexesToRowCount(
                    this.indexes,
                    ExoCollection.isNotNull(this.columns) ? this.columns.getFirst().length() : 0,
                    this.indexCreationRule != null ? this.indexCreationRule : STANDARD_INDEX_CREATION_RULE
            );
        }

        /**
         * Установка индексов парадигматической таблицы.
         * @author Namespace Stedd
         * @param indexes индексы таблицы
         * @return Конструктор парадигматической таблицы
         */
        public Builder<C, T> setIndexes(C indexes) {
            this.indexes = indexes;
            this.updateIndexes();
            return this;
        }

        /**
         * Установка правила создания индекса таблицы.
         * @author Namespace Stedd
         * @param indexCreationRule правило создания индекса таблицы
         * @return Конструктор парадигматической таблицы
         */
        public Builder<C, T> setIndexCreationRule(IndexCreationRule indexCreationRule) {
            this.indexCreationRule = indexCreationRule;
            this.updateIndexes();
            return this;
        }

        /**
         * Добавление новых столбцов.
         * @author Namespace Stedd
         * @param columns новые столбцы
         * @return Конструктор парадигматической таблицы
         */
        @SafeVarargs
        public final Builder<C, T> addColumns(C... columns) {
            mergeColumns(this.columns, columns);
            return this;
        }

        /**
         * Обновление системы вывода информации.
         * @author Namespace Stedd
         * @param outputSystem система вывода информации
         * @return Конструктор парадигматической таблицы
         */
        public Builder<C, T> setOutputSystem(OutputSystem outputSystem) {
            this.outputSystem = outputSystem;
            return this;
        }

        /**
         * Обновление правила создания экземпляра таблицы.
         * @author Namespace Stedd
         * @param tableCreationRule правило создания экземпляра таблицы
         * @return Конструктор парадигматической таблицы
         */
        public Builder<C, T> setTableCreationRule(CreationRule<C, T> tableCreationRule) {
            this.tableCreationRule = tableCreationRule;
            return this;
        }

        /**
         * Обновление правила создания экземпляра столбца.
         * @author Namespace Stedd
         * @param columnCreationRule правило создания экземпляра столбца
         * @return Конструктор парадигматической таблицы
         */
        public Builder<C, T> setColumnCreationRule(Column.CreationRule<C> columnCreationRule) {
            this.columnCreationRule = columnCreationRule;
            return this;
        }

        /**
         * Формирование парадигматической таблицы.
         * @author Namespace Stedd
         * @return парадигматическая таблицы
         */
        public T build() {
            return this.tableCreationRule.create(
                    this.indexes,
                    this.columns,
                    this.outputSystem,
                    this.tableCreationRule,
                    this.columnCreationRule,
                    this.indexCreationRule
            );
        }

    }

}
