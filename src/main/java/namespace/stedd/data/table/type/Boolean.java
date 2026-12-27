package namespace.stedd.data.table.type;

import namespace.stedd.data.table.Data;
import namespace.stedd.data.type.ExoBoolean;
import namespace.stedd.data.type.ExoString;

/**
 * Логические данные столбца.
 * @author Namespace Stedd
 */
public class Boolean implements Data {

    /**
     * Логические данные.
     */
    private java.lang.Boolean data;

    /**
     * Создание пустых логических данных столбца.
     * @author Namespace Stedd
     */
    public Boolean() {
        this.data = null;
    }

    /**
     * Создание логических данных столбца.
     * @author Namespace Stedd
     * @param data логические данные
     */
    public Boolean(Object data) {
        this.data = ExoBoolean.parseBoolean(data, null);
    }

    /**
     * Создание логических данных столбца.
     * @author Namespace Stedd
     * @param data логические данные
     * @return логические данные столбца
     */
    public static Boolean of(Object data) {
        return new Boolean(data);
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
        this.data = ExoBoolean.parseBoolean(value, null);
    }

    /**
     * Преобразование логических данных в строку.
     * @author Namespace Stedd
     * @return строчные логические данные
     */
    @Override
    public String toString() {
        return this.value();
    }

}
