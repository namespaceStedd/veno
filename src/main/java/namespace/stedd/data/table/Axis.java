package namespace.stedd.data.table;

import namespace.stedd.data.type.ExoCollection;

import java.util.List;

/**
 * Тип оси таблицы.
 * @author Namespace Stedd
 */
public enum Axis {

    /**
     * Столбец.
     */
    Column,

    /**
     * Строка.
     */
    Index,

    ;

    /**
     * Класс-вектор осей.
     *
     * @param columns список столбцов таблицы.
     * @param indexes список строк таблицы.
     * @author Namespace Stedd
     */
    public record Vector(List<String> columns, List<String> indexes) {

        /**
         * Создание класса-вектора осей.
         *
         * @param columns список столбцов таблицы
         * @param indexes список строк таблицы
         * @return класс-вектор осей
         * @author Namespace Stedd
         */
        public static Vector of(List<String> columns, List<String> indexes) {
            return new Vector(columns, indexes);
        }

        /**
         * Получение списка столбцов таблицы.
         *
         * @return список столбцов таблицы
         * @author Namespace Stedd
         */
        @Override
        public List<String> columns() {
            return this.columns;
        }

        /**
         * Получение список строк таблицы.
         *
         * @return списка строк таблицы
         * @author Namespace Stedd
         */
        @Override
        public List<String> indexes() {
            return this.indexes;
        }

        /**
         * Преобразование класса-вектора осей в строку.
         *
         * @return строчный класс-вектор осей
         * @author Namespace Stedd
         */
        @Override
        public String toString() {
            return "AxisVector{columns=[" + ExoCollection.toListString(this.columns, ",") + "];indexes=[" + ExoCollection.toListString(this.indexes, ",") + "]}";
        }

    }

}
