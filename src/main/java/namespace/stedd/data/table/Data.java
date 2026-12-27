package namespace.stedd.data.table;

import namespace.stedd.data.type.*;

/**
 * Ячейка данных таблицы.
 *
 * @author Namespace Stedd
 */
public interface Data extends ExObject {

    /**
     * Пустая ячейка данных таблицы.
     */
    Data EMPTY = new Data() {

        /**
         * Получение значения ячейки данных таблицы.
         * @author Namespace Stedd
         * @return значение ячейки данных таблицы
         */
        @Override
        public String value() {
            return "";
        }

        /**
         * Обновление значения ячейки данных таблицы.
         * @author Namespace Stedd
         * @param value значение ячейки данных таблицы
         */
        @Override
        public void update(Object value) {

        }

        /**
         * Преобразование пустой ячейки таблицы в строку..
         * @author Namespace Stedd
         * @return строчная пустая ячейка таблицы
         */
        @Override
        public String toString() {
            return this.value();
        }

    };

    /**
     * Получение значения ячейки данных таблицы.
     *
     * @return значение ячейки данных таблицы
     * @author Namespace Stedd
     */
    String value();

    /**
     * Обновление значения ячейки данных таблицы.
     *
     * @param value значение ячейки данных таблицы
     * @author Namespace Stedd
     */
    void update(Object value);

    /**
     * Получение длины данных.
     *
     * @return длина данных
     * @author Namespace Stedd
     */
    default int length() {
        return this.value().length();
    }

    /**
     * Перечисление возможных типов данных ячейки.
     * @author Namespace Stedd
     */
    enum Type {

        /**
         * Логический тип ячейки.
         */
        Boolean,

        /**
         * Категориальный тип ячейки.
         */
        Categorical,

        /**
         * Временной тип ячейки.
         */
        DateTime,

        /**
         * Числовой тип ячейки.
         */
        Integer,

        /**
         * Дробный тип ячейки.
         */
        Fractional,

        ;

        /**
         * Проверка общего типа данных у перечисляемых ячеек.
         * @author Namespace Stedd
         * @param data ячейки таблицы
         * @return общий тип данных
         */
        public static Type checkType(Data... data) {
            boolean seemsLikeDateTime = true,
                    seemsLikeBoolean = true,
                    seemsLikeInteger = true,
                    seemsLikeFractional = true;
            if (data.length == 0) return Categorical;
            for (Data cell : data) {
                seemsLikeDateTime &= ExoTime.isDateTime(cell.value());
                seemsLikeBoolean &= ExoBoolean.isBoolean(cell.value());
                seemsLikeInteger &= ExoNumber.isInteger(cell.value());
                seemsLikeFractional &= ExoNumber.isDouble(cell.value());
            }
            if (seemsLikeDateTime) return DateTime;
            else if (seemsLikeBoolean) return Boolean;
            else if (seemsLikeInteger) return Integer;
            else if (seemsLikeFractional) return Fractional;
            return Categorical;
        }

        /**
         * Проверка общего типа данных у перечисляемых ячеек.
         * @author Namespace Stedd
         * @param dateTimePattern паттерн Временного типа
         * @param data ячейки таблицы
         * @return общий тип данных
         */
        @Deprecated
        public static Type checkType(String dateTimePattern, Data... data) {
            boolean seemsLikeDateTime = true,
                    seemsLikeBoolean = true,
                    seemsLikeInteger = true,
                    seemsLikeFractional = true;
            if (data.length == 0) return Categorical;
            for (Data cell : data) {
                seemsLikeDateTime &= ExoTime.isDateTime(dateTimePattern, cell.value());
                seemsLikeBoolean &= ExoBoolean.isBoolean(cell.value());
                seemsLikeInteger &= ExoNumber.isInteger(cell.value());
                seemsLikeFractional &= ExoNumber.isDouble(cell.value());
            }
            if (seemsLikeDateTime) return DateTime;
            else if (seemsLikeBoolean) return Boolean;
            else if (seemsLikeInteger) return Integer;
            else if (seemsLikeFractional) return Fractional;
            return Categorical;
        }

    }

    /**
     * Простая ячейка-запись данных таблицы.
     * @author Namespace Stedd
     */
    class Record implements Data {

        /**
         * Значение ячейки данных таблицы.
         */
        private String value;

        /**
         * Создание простой ячейки-записи данных таблицы.
         * @author Namespace Stedd
         */
        public Record() {
            this.value = "";
        }

        /**
         * Создание простой ячейки-записи данных таблицы.
         * @author Namespace Stedd
         * @param value значение ячейки данных таблицы
         */
        public Record(String value) {
            this.value = value;
        }

        /**
         * Создание простой ячейки-записи данных таблицы.
         * @author Namespace Stedd
         * @param value значение ячейки данных таблицы
         * @return простая ячейка-запись данных таблицы
         */
        public static Record of(String value) {
            return new Record(value);
        }

        /**
         * Получение значения ячейки данных таблицы.
         * @author Namespace Stedd
         * @return значение ячейки данных таблицы
         */
        @Override
        public String value() {
            return this.value;
        }

        /**
         * Обновление значения ячейки данных таблицы.
         * @author Namespace Stedd
         * @param value значение ячейки данных таблицы
         */
        @Override
        public void update(Object value) {
            this.value = ExoString.parseString(value, "");
        }

        /**
         * Преобразование простой ячейки-записи данных таблицы в строку.
         * @author Namespace Stedd
         * @return строчная простая ячейка-запись данных таблицы
         */
        @Override
        public String toString() {
            return this.value();
        }

    }

}
