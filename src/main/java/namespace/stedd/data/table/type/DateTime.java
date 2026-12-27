package namespace.stedd.data.table.type;

import namespace.stedd.data.table.Data;
import namespace.stedd.data.type.ExoString;
import namespace.stedd.data.type.ExoTime;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static namespace.stedd.data.type.ExoTime.Format.LOCAL_DATETIME_FORMAT;

/**
 * Временные данные столбца.
 * @author Namespace Stedd
 */
public class DateTime implements Data {

    /**
     * Временные данные.
     */
    private LocalDateTime data;

    /**
     * Формат Времени.
     */
    private DateTimeFormatter format;

    /**
     * Создание пустых Временных данных столбца.
     * @author Namespace Stedd
     */
    public DateTime() {
        this.data = null;
        this.format = null;
    }

    /**
     * Создание Временных данных столбца.
     * @author Namespace Stedd
     * @param data Временные данные
     * @param format формат Времени
     */
    public DateTime(Object data, String format) {
        this.data = ExoTime.parseTime(data, format, null);
        this.format = DateTimeFormatter.ofPattern(format);
    }

    /**
     * Создание Временных данных столбца.
     * @author Namespace Stedd
     * @param data Временные данные
     * @param format формат Времени
     */
    public DateTime(Object data, DateTimeFormatter format) {
        this.data = ExoTime.parseTime(data, format, null);
        this.format = format;
    }

    /**
     * Создание Временных данных столбца.
     * @author Namespace Stedd
     * @param data Временные данные
     * @return Временные данные столбца
     */
    public static DateTime of(Object data) {
        return new DateTime(data, LOCAL_DATETIME_FORMAT.getFormatter());
    }

    /**
     * Создание Временных данных столбца.
     * @author Namespace Stedd
     * @param data Временные данные
     * @param format формат Времени
     * @return Временные данные столбца
     */
    public static DateTime of(Object data, String format) {
        return new DateTime(data, format);
    }

    /**
     * Создание Временных данных столбца.
     * @author Namespace Stedd
     * @param data Временные данные
     * @param format формат Времени
     * @return Временные данные столбца
     */
    public static DateTime of(Object data, DateTimeFormatter format) {
        return new DateTime(data, format);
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
        this.data = ExoTime.parseTime(value, this.format, null);
    }

    /**
     * Обновление формата Времени.
     * @author Namespace Stedd
     * @param format формат Времени
     */
    public void updateFormat(String format) {
        this.format = DateTimeFormatter.ofPattern(format);
    }

    /**
     * Обновление формата Времени.
     * @author Namespace Stedd
     * @param format формат Времени
     */
    public void updateFormat(DateTimeFormatter format) {
        this.format = format;
    }

    /**
     * Преобразование Временных данных в строку.
     * @author Namespace Stedd
     * @return строчные Временные данные
     */
    @Override
    public String toString() {
        return this.value();
    }

}
