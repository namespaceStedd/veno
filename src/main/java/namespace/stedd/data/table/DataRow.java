package namespace.stedd.data.table;

import java.util.Map;

/**
 * Строка данных таблицы.
 * @author Namespace Stedd
 */
public interface DataRow {
    String getInfo(Column column);   // Получение информации по столбцу
    Map<Column, String> getInfo(Column[] columns);   // Получение информации по всей строке
}
