package namespace.stedd.data.table.type;

import namespace.stedd.data.table.Data;
import namespace.stedd.data.type.ExoNumber;
import namespace.stedd.data.type.ExoString;

/**
 * Дробные данные столбца.
 * @author Namespace Stedd
 */
public class Fractional implements Data {

    /**
     * Дробные данные.
     */
    private Double data;

    /**
     * Создание пустых дробных данных столбца.
     * @author Namespace Stedd
     */
    public Fractional() {
        this.data = null;
    }

    /**
     * Создание дробных данных столбца.
     * @author Namespace Stedd
     * @param data дробные данные
     */
    public Fractional(Object data) {
        this.data = ExoNumber.parseNumber(data, null);
    }

    /**
     * Создание дробных данных столбца.
     * @author Namespace Stedd
     * @param data дробные данные
     * @return дробные данные столбца
     */
    public static Fractional of(Object data) {
        return new Fractional(data);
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
        this.data = ExoNumber.parseNumber(value, null);
    }

    /**
     * Преобразование дробных данных в строку.
     * @author Namespace Stedd
     * @return строчные дробные данные
     */
    @Override
    public String toString() {
        return this.value();
    }

}
