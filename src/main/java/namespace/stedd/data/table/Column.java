package namespace.stedd.data.table;

import namespace.stedd.data.table.type.*;
import namespace.stedd.data.table.type.Boolean;
import namespace.stedd.data.type.ExoCollection;
import namespace.stedd.data.type.ExoNumber;
import namespace.stedd.data.type.ExoString;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Парадигматическая колонка таблицы.
 * @author Namespace Stedd
 */
public abstract class Column {

    /**
     * Название столбца.
     */
    protected String name;

    /**
     * Тип данных столбца.
     */
    protected Data.Type type;

    /**
     * Данные столбца.
     */
    protected final List<Data> data;

    /**
     * Ограничение столбца.
     */
    protected Integer limit;

    /**
     * Правило создания экземпляра столбца.
     */
    protected CreationRule<? extends Column> columnCreationRule;



    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param columnCreationRule правило создания экземпляра столбца
     * @param data данные столбца
     */
    protected Column(String name, CreationRule<?> columnCreationRule, Data... data) {
        this.name = name;
        this.data = ExoCollection.toList(data);
        this.limit = null;
        this.columnCreationRule = columnCreationRule;
        this.updateType();
    }

    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param columnCreationRule правило создания экземпляра столбца
     * @param data данные столбца
     */
    protected Column(String name, CreationRule<?> columnCreationRule, List<Data> data) {
        this.name = name;
        this.data = data;
        this.limit = null;
        this.columnCreationRule = columnCreationRule;
        this.updateType();
    }

    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param limit ограничение столбца
     * @param columnCreationRule правило создания экземпляра столбца
     * @param data данные столбца
     */
    protected Column(String name, int limit, CreationRule<?> columnCreationRule, Data... data) {
        this.name = name;
        this.data = ExoCollection.toList(data);
        this.limit = limit;
        this.columnCreationRule = columnCreationRule;
        this.updateType();
    }

    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param limit ограничение столбца
     * @param columnCreationRule правило создания экземпляра столбца
     * @param data данные столбца
     */
    protected Column(String name, int limit, CreationRule<?> columnCreationRule, List<Data> data) {
        this.name = name;
        this.data = data;
        this.limit = limit;
        this.columnCreationRule = columnCreationRule;
        this.updateType();
    }



    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param data данные столбца
     * @return парадигматическая колонка таблицы
     */
    public static Column of(String name, Data... data) {
        return of(name, COLUMN_CREATION_RULE, data);
    }

    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param data данные столбца
     * @return парадигматическая колонка таблицы
     */
    public static Column of(String name, List<Data> data) {
        return of(name, COLUMN_CREATION_RULE, data);
    }

    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param limit ограничение столбца
     * @param data данные столбца
     * @return парадигматическая колонка таблицы
     */
    public static Column of(String name, int limit, Data... data) {
        return of(name, limit, COLUMN_CREATION_RULE, data);
    }

    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param limit ограничение столбца
     * @param data данные столбца
     * @return парадигматическая колонка таблицы
     */
    public static Column of(String name, int limit, List<Data> data) {
        return of(name, limit, COLUMN_CREATION_RULE, data);
    }



    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param creationRule правило создания экземпляра столбца
     * @param data данные столбца
     * @return парадигматическая колонка таблицы
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column> C of(String name, CreationRule<C> creationRule, Data... data) {
        return creationRule.create(name, data);
    }

    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param creationRule правило создания экземпляра столбца
     * @param data данные столбца
     * @return парадигматическая колонка таблицы
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column> C of(String name, CreationRule<C> creationRule, List<Data> data) {
        return creationRule.create(name, data);
    }

    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param limit ограничение столбца
     * @param creationRule правило создания экземпляра столбца
     * @param data данные столбца
     * @return парадигматическая колонка таблицы
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column> C of(String name, int limit, CreationRule<C> creationRule, Data... data) {
        return creationRule.create(name, limit, data);
    }

    /**
     * Создание парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param name название столбца
     * @param limit ограничение столбца
     * @param creationRule правило создания экземпляра столбца
     * @param data данные столбца
     * @return парадигматическая колонка таблицы
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column> C of(String name, int limit, CreationRule<C> creationRule, List<Data> data) {
        return creationRule.create(name, limit, data);
    }



    /**
     * Получение названия столбца.
     * @author Namespace Stedd
     * @return название столбца
     */
    public String getName() {
        return this.name;
    }

    /**
     * Переименование столбца.
     * @author Namespace Stedd
     * @param name новое название столбца
     */
    public void rename(String name) {
        this.name = name;
    }

    /**
     * Получение количества перенесённых из-за ограничения строк в строке названия колонки.
     * @author Namespace Stedd
     * @return количество перенесённых строк в названии колонки
     */
    public int getNameBrokenRowCount() {
        return (int) Math.ceil(this.name.length() / (double) this.getLimit());
    }



    /**
     * Получение типа данных столбца.
     * @author Namespace Stedd
     * @return тип данных столбца
     */
    public Data.Type getType() {
        return this.type;
    }

    /**
     * Обновление типа данных столбца.
     * @author Namespace Stedd
     */
    public void updateType() {
        this.type = Data.Type.checkType(ExoCollection.toArray(this.data, Data.class));
    }



    /**
     * Получение количества строк столбца.
     * @author Namespace Stedd
     * @return количество строк столбца
     */
    public int length() {
        return this.data != null ? this.data.size() : 0;
    }

    /**
     * Получение ширины данных ячейки по индексу.
     * @author Namespace Stedd
     * @param index индекс ячейки
     * @return ширина данных ячейки
     */
    public int width(int index) {
        return this.getCell(index).length();
    }

    /**
     * Получение максимальной ширины колонки.
     * @author Namespace Stedd
     * @return максимальная ширина колонки
     */
    public int maxWidth() {
        int maxWidth = Math.min(this.name.length(), this.getLimit());
        for (Data data : this.data) {
            // noinspection CanBeReplacedWithMathClamp
            maxWidth = Math.min(Math.max(maxWidth, data.length()), this.getLimit());
        }
        return maxWidth;
    }

    /**
     * Получение количества перенесённых из-за ограничения подстрок в строке.
     * @author Namespace Stedd
     * @param index индекс строки
     * @return количество перенесённых подстрок в строке
     */
    public int getCountOfBrokenRow(int index) {
        return index < 0 ? this.getNameBrokenRowCount() : (int) Math.ceil(this.getCell(index).length() / (double) this.getLimit());
    }

    /**
     * Получение данных столбца.
     * @author Namespace Stedd
     * @return данные столбца
     */
    public List<Data> getData() {
        return this.data != null ? this.data : new ArrayList<>();
    }

    /**
     * Добавление данных в столбец по указанному индексу.
     * @author Namespace Stedd
     * @param data добавляемые данные
     */
    public void add(Data... data) {
        this.add(this.data.size(), data);
        this.updateType();
    }

    /**
     * Добавление данных в столбец по указанному индексу.
     * @author Namespace Stedd
     * @param index индекс позиции, на которую добавляются данные
     * @param data добавляемые данные
     */
    public void add(int index, Data... data) {
        index = Math.clamp(index, 0, this.data.size());
        for (Data newData : data) {
            this.data.add(index, newData);
        }
        this.updateType();
    }

    /**
     * Удаление данных по индексам строк.
     * @author Namespace Stedd
     * @param indexes индексы строк
     */
    public void delete(int... indexes) {
        Arrays.sort(indexes);
        for (int i = indexes.length - 1; 0 <= i; i--) {
            int index = indexes[i];
            if (0 <= index && index < this.length()) {
                this.data.remove(index);
            }
        }
    }

    /**
     * Удаление данных столбца.
     * @author Namespace Stedd
     */
    public void clearData() {
        this.data.clear();
    }

    /**
     * Получение ячейки таблицы.
     * @author Namespace Stedd
     * @param index индекс ячейки
     * @return данные ячейки
     */
    public Data getCell(int index) {
        return index < 0 ? Data.Record.of(this.name) : index < this.data.size() ? this.data.get(index) : Data.EMPTY;
    }

    /**
     * Получение типизированной ячейки таблицы.
     * @author Namespace Stedd
     * @param index индекс ячейки
     * @return типизированные данные ячейки
     */
    public Data getTypedCell(int index) {
        String cell = this.getCell(index).value();
        return switch (this.type) {
            case Boolean -> Boolean.of(cell);
            case Categorical -> Categorical.of(cell);
            case DateTime -> DateTime.of(cell);
            case Integer -> Numeric.of(cell);
            case Fractional -> Fractional.of(cell);
        };
    }

    /**
     * Получение ячейки таблицы.
     * @author Namespace Stedd
     * @param index индекс ячейки
     * @return данные ячейки
     */
    public String[] getData(int index) {
        String data = this.getCell(index).value();
        return this.isLimited() ? ExoString.split(data, this.getLimit()) : new String[] { data };
    }

    /**
     * Получение ячейки таблицы.
     * @author Namespace Stedd
     * @param index индекс ячейки
     * @param length длина массива ячейки
     * @return данные ячейки
     */
    public String[] getData(int index, int length) {
        return ExoCollection.leadToLength(length, " ".repeat(this.maxWidth()), this.getData(index));
    }

    /**
     * Изменение значения ячейки.
     * @author Namespace Stedd
     * @param oldValue старое значение ячейки
     * @param newValue новое значение ячейки
     */
    public void replace(String oldValue, String newValue) {
        for (Data data : this.data) {
            if (data.value().equals(oldValue)) {
                data.update(newValue);
            }
        }
        this.updateType();
    }

    /**
     * Изменение ячейки.
     * @author Namespace Stedd
     * @param oldData старая ячейка
     * @param newData новая ячейка
     */
    public void replace(Data oldData, Data newData) {
        for (int i = 0; i < this.data.size(); i++) {
            if (this.data.get(i).equals(oldData)) {
                this.data.remove(i);
                this.data.add(i, newData);
            }
        }
        this.updateType();
    }



    /**
     * Получение показателя присутствия ограничения по количеству символов столбца.
     * @author Namespace Stedd
     * @return показатель присутствия ограничения по количеству символов столбца
     */
    public boolean isLimited() {
        return this.limit != null;
    }

    /**
     * Получение ограничения столбца.
     * @author Namespace Stedd
     * @return ограничение столбца
     */
    public int getLimit() {
        return ExoNumber.parseInteger(this.limit, Integer.MAX_VALUE);
    }

    /**
     * Обновление ограничения по столбцу.
     * @author Namespace Stedd
     * @param limit ограничение столбца
     */
    public void setLimit(int limit) {
        this.limit = limit;
    }

    /**
     * Удаление ограничения по столбцу.
     * @author Namespace Stedd
     */
    public void removeLimit() {
        this.limit = null;
    }



    /**
     * Преобразование колонки таблицы в строку.
     * @author Namespace Stedd
     * @return строчная колонка таблицы
     */
    @Override
    public String toString() {
        return "Колонка \"" + this.name +
                "\", ограничение " + (this.isLimited() ? this.limit : "отсутствует") +
                ", данных: " + this.data.size() + " штук" +
                ", тип: " + this.type;
    }



    /**
     * Копирование парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @return скопированная парадигматическая колонка таблицы
     * @param <C> тип парадигматической колонки
     */
    public <C extends Column> C copy() {
        List<Data> copyList = new ArrayList<>();
        for (Data data : this.data) {
            copyList.add(data.copy());
        }
        // noinspection unchecked
        return (C) this.columnCreationRule.create(this.name, this.getLimit(), copyList);
    }

    /**
     * Заполнить массив колонок до определённой длины.
     * @author Namespace Stedd
     * @param columns список колонок
     * @param columnsLength необходимая длина
     * @param columnCreationRule правило создания экземпляра столбца
     * @return список обновлённых колонок
     * @param <C> тип парадигматической колонки
     */
    public static <C extends Column> List<C> leadToColumnsLength(List<C> columns, int columnsLength, Column.CreationRule<C> columnCreationRule) {
        int difference = columnsLength - columns.size();
        if (difference <= 0) {
            return columns;
        }
        int rowsLength = Table.getRowCount(columns);
        for (int i = 0; i < difference; i++) {
            int columnNumber = columns.size() + 1;   // + i;
            C column = leadToRowsLength(columnCreationRule.create("№" + columnNumber), rowsLength);
            columns.add(column);
        }
        return columns;
    }

    /**
     * Приведение количества строк столбцов к указанному.
     * @author Namespace Stedd
     * @param columns список столбцов
     * @param rowsLength количество строк
     * @return список столбцов с приведённым количеством строк
     * @param <C> тип парадигматической колонки
     */
    protected static <C extends Column> List<C> leadToRowsLength(List<C> columns, int rowsLength) {
        if (!ExoCollection.isNotNull(columns)) return columns;
        for (C column : columns) {
            leadToRowsLength(column, rowsLength);
        }
        return columns;
    }

    /**
     * Приведение количества строк столбца к указанному.
     * @author Namespace Stedd
     * @param column столбец
     * @param rowsLength количество строк
     * @return столбец с приведённым количеством строк
     * @param <C> тип парадигматической колонки
     */
    protected static <C extends Column> C leadToRowsLength(C column, int rowsLength) {
        while (column.length() > rowsLength) column.getData().removeLast();
        while (column.length() < rowsLength) column.getData().add(Data.EMPTY);
        return column;
    }

    /**
     * Объединение столбцов.
     * @author Namespace Stedd
     * @param originColumns исходные столбцы
     * @param newColumns новые столбцы
     * @return объединённые столбцы
     * @param <C> тип парадигматической колонки
     */
    @SafeVarargs
    public static <C extends Column> List<C> mergeColumns(List<C> originColumns, C... newColumns) {
        // Получение количества строк после объединения
        int totalRowsCount = 0;
        for (C originColumn : originColumns) {
            totalRowsCount = Math.max(totalRowsCount, originColumn.length());
        }
        for (C newColumn : newColumns) {
            totalRowsCount = Math.max(totalRowsCount, newColumn.length());
        }
        // Обновление исходных столбцов в соответствии с новым количеством строк
        leadToRowsLength(originColumns, totalRowsCount);
        // Обновление новых столбцов и добавление в исходный список
        for (C newColumn : newColumns) {
            originColumns.add(leadToRowsLength(newColumn, totalRowsCount));
        }
        // Возвращение объединённого списка
        return originColumns;
    }

    /**
     * Объединение столбцов.
     * @author Namespace Stedd
     * @param originColumns исходные столбцы
     * @param newColumns новые столбцы
     * @return объединённые столбцы
     * @param <C> тип парадигматической колонки
     */
    @SafeVarargs
    public static <C extends Column> List<C> mergeColumns(C[] originColumns, C... newColumns) {
        return mergeColumns(ExoCollection.toList(originColumns), newColumns);
    }



    /**
     * Правило создания экземпляра парадигматической колонки таблицы.
     * @author Namespace Stedd
     * @param <C> тип парадигматической колонки
     */
    public interface CreationRule<C extends Column> {

        /**
         * Создание экземпляра парадигматической колонки таблицы.
         * @author Namespace Stedd
         * @param name название столбца
         * @param data данные столбца
         * @return экземпляр парадигматической колонки таблицы
         */
        C create(String name, Data... data);

        /**
         * Создание экземпляра парадигматической колонки таблицы.
         * @author Namespace Stedd
         * @param name название столбца
         * @param data данные столбца
         * @return экземпляр парадигматической колонки таблицы
         */
        default C create(String name, List<Data> data) {
            C column = this.create(name, ExoCollection.toArray(data, Data.class));
            column.columnCreationRule = this;
            return column;
        }

        /**
         * Создание экземпляра парадигматической колонки таблицы.
         * @author Namespace Stedd
         * @param name название столбца
         * @param limit ограничение столбца
         * @param data данные столбца
         * @return экземпляр парадигматической колонки таблицы
         */
        default C create(String name, int limit, Data... data) {
            C column = this.create(name, data);
            column.limit = limit;
            column.columnCreationRule = this;
            return column;
        }

        /**
         * Создание экземпляра парадигматической колонки таблицы.
         * @author Namespace Stedd
         * @param name название столбца
         * @param limit ограничение столбца
         * @param data данные столбца
         * @return экземпляр парадигматической колонки таблицы
         */
        default C create(String name, int limit, List<Data> data) {
            return this.create(name, limit, ExoCollection.toArray(data, Data.class));
        }

        /**
         * Создание экземпляра парадигматической колонки таблицы.
         * @author Namespace Stedd
         * @param name название столбца
         * @param columnCreationRule правило создания экземпляра столбца
         * @param data данные столбца
         * @return экземпляр парадигматической колонки таблицы
         */
        @Deprecated
        default C create(String name, CreationRule<C> columnCreationRule, Data... data) {
            C column = this.create(name, data);
            column.columnCreationRule = columnCreationRule;
            return column;
        }

        /**
         * Создание экземпляра парадигматической колонки таблицы.
         * @author Namespace Stedd
         * @param name название столбца
         * @param columnCreationRule правило создания экземпляра столбца
         * @param data данные столбца
         * @return экземпляр парадигматической колонки таблицы
         */
        @Deprecated
        default C create(String name, CreationRule<C> columnCreationRule, List<Data> data) {
            return this.create(name, columnCreationRule, ExoCollection.toArray(data, Data.class));
        }

        /**
         * Создание экземпляра парадигматической колонки таблицы.
         * @author Namespace Stedd
         * @param name название столбца
         * @param limit ограничение столбца
         * @param columnCreationRule правило создания экземпляра столбца
         * @param data данные столбца
         * @return экземпляр парадигматической колонки таблицы
         */
        @Deprecated
        default C create(String name, int limit, CreationRule<C> columnCreationRule, Data... data) {
            C column = this.create(name, columnCreationRule, data);
            column.limit = limit;
            return column;
        }

        /**
         * Создание экземпляра парадигматической колонки таблицы.
         * @author Namespace Stedd
         * @param name название столбца
         * @param limit ограничение столбца
         * @param columnCreationRule правило создания экземпляра столбца
         * @param data данные столбца
         * @return экземпляр парадигматической колонки таблицы
         */
        @Deprecated
        default C create(String name, int limit, CreationRule<C> columnCreationRule, List<Data> data) {
            return this.create(name, limit, columnCreationRule, ExoCollection.toArray(data, Data.class));
        }

    }

    /**
     * Правило создания парадигматической колонки таблицы.
     */
    public static final CreationRule<Column> COLUMN_CREATION_RULE = new CreationRule<>() {
        @Override
        public Column create(String name, Data... data) {
            return new Column(name, this, data) {};
        }
    };

}
