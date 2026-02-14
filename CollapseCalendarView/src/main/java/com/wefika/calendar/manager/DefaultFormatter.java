package com.wefika.calendar.manager;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.wefika.calendar.manager.CalendarUnit.CalendarType;

import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/**
 * Created by Blaz Solar on 26/04/15.
 */
public class DefaultFormatter implements Formatter {

    private final DateTimeFormatter dayFormatter;
    private final DateTimeFormatter weekHeaderFormatter;
    private final DateTimeFormatter monthHeaderFormatter;

    public DefaultFormatter() {
        this("E", "'week' w", "MMMM yyyy");
    }

    public DefaultFormatter(@NonNull String dayPattern, @NonNull String weekPattern, @NonNull String monthPattern) {
        dayFormatter = DateTimeFormat.forPattern(dayPattern);
        weekHeaderFormatter = DateTimeFormat.forPattern(weekPattern);
        monthHeaderFormatter = DateTimeFormat.forPattern(monthPattern);
    }

    @Override public String getDayName(@NonNull LocalDate date) {
        return date.toString(dayFormatter);
    }

    @Override public String getHeaderText(@CalendarType int type, @NonNull LocalDate from, @NonNull LocalDate to) {
        switch (type) {
            case CalendarUnit.TYPE_WEEK:
                return from.getWeekOfWeekyear()+" Тиждень";
            case CalendarUnit.TYPE_MONTH:
                switch (from.getMonthOfYear()){
                    case 1: return "Січень "+from.getYear();
                    case 2: return "Лютий "+from.getYear();
                    case 3: return "Березень "+from.getYear();
                    case 4: return "Квітень "+from.getYear();
                    case 5: return "Травень "+from.getYear();
                    case 6: return "Червень "+from.getYear();
                    case 7: return "Липень "+from.getYear();
                    case 8: return "Серпень "+from.getYear();
                    case 9: return "Вересень "+from.getYear();
                    case 10: return "Жовтень "+from.getYear();
                    case 11: return "Листопад "+from.getYear();
                    case 12: return "Грудень "+from.getYear();

                };
            default:
                throw new IllegalStateException("Unknown calendar type");
        }
    }
}
