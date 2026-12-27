package namespace.stedd.data.table.type;

import namespace.stedd.data.table.Data;
import namespace.stedd.data.type.ExoString;

/**
 * Категориальные данные столбца.
 * @author Namespace Stedd
 */
public class Categorical implements Data {

    /**
     * Категориальные данные.
     */
    private String data;

    /**
     * Создание пустых категориальных данных столбца.
     * @author Namespace Stedd
     */
    public Categorical() {
        this.data = null;
    }

    /**
     * Создание категориальных данных столбца.
     * @author Namespace Stedd
     * @param data категориальные данные
     */
    public Categorical(Object data) {
        this.data = ExoString.parseString(data, null);
    }

    /**
     * Создание категориальных данных столбца.
     * @author Namespace Stedd
     * @param data категориальные данные
     * @return категориальные данные столбца
     */
    public static Categorical of(Object data) {
        return new Categorical(data);
    }

    /**
     * Получение значения ячейки данных таблицы.
     * @author Namespace Stedd
     * @return значение ячейки данных таблицы
     */
    @Override
    public String value() {
        return this.data;
    }

    /**
     * Обновление значения ячейки данных таблицы.
     * @author Namespace Stedd
     * @param value значение ячейки данных таблицы
     */
    @Override
    public void update(Object value) {
        this.data = ExoString.parseString(value, null);
    }

    /**
     * Преобразование категориальных данных в строку.
     * @author Namespace Stedd
     * @return строчные категориальные данные
     */
    @Override
    public String toString() {
        return this.value();
    }

}
