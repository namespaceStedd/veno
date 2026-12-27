package namespace.stedd.data.table.type;

import namespace.stedd.data.table.Data;
import namespace.stedd.data.type.ExoNumber;
import namespace.stedd.data.type.ExoString;

/**
 * Целочисловые данные столбца.
 * @author Namespace Stedd
 */
public class Numeric implements Data {

    /**
     * Целочисловые данные.
     */
    private Long data;

    /**
     * Создание пустых целочисловых данных столбца.
     * @author Namespace Stedd
     */
    public Numeric() {
        this.data = null;
    }

    /**
     * Создание целочисловых данных столбца.
     * @author Namespace Stedd
     * @param data целочисловые данные
     */
    public Numeric(Object data) {
        this.data = ExoNumber.parseLong(data, null);
    }

    /**
     * Создание целочисловых данных столбца.
     * @author Namespace Stedd
     * @param data целочисловые данные
     * @return целочисловые данные столбца
     */
    public static Numeric of(Object data) {
        return new Numeric(data);
    }

    /**
     * Получение значения ячейки данных таблицы.
     * @author Namespace Stedd
     * @return значение ячейки данных таблицы
     */
    @Override
    public String value() {
        return ExoString.parseString(this.data, null);
    }

    /**
     * Обновление значения ячейки данных таблицы.
     * @author Namespace Stedd
     * @param value значение ячейки данных таблицы
     */
    @Override
    public void update(Object value) {
        this.data = ExoNumber.parseLong(value, null);
    }

    /**
     * Преобразование целочисловых данных в строку.
     * @author Namespace Stedd
     * @return строчные целочисловые данные
     */
    @Override
    public String toString() {
        return this.value();
    }

}
