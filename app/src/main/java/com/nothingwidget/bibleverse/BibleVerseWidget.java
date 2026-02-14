package com.nothingwidget.bibleverse;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class BibleVerseWidget extends AppWidgetProvider {

    private static final String[] VERSES = {
        "For God so loved the world that he gave his one and only Son, that whoever believes in him shall not perish but have eternal life.",
        "I can do all this through him who gives me strength.",
        "The Lord is my shepherd, I lack nothing.",
        "Trust in the Lord with all your heart and lean not on your own understanding.",
        "Be still, and know that I am God.",
        "The Lord is my light and my salvation—whom shall I fear?",
        "And we know that in all things God works for the good of those who love him.",
        "Cast all your anxiety on him because he cares for you.",
        "Peace I leave with you; my peace I give you.",
        "The name of the Lord is a fortified tower; the righteous run to it and are safe.",
        "But those who hope in the Lord will renew their strength.",
        "Do not be anxious about anything, but in every situation, by prayer and petition, present your requests to God.",
        "The Lord is close to the brokenhearted and saves those who are crushed in spirit.",
        "For I know the plans I have for you, declares the Lord, plans to prosper you.",
        "Love is patient, love is kind. It does not envy, it does not boast.",
        "Jesus answered, I am the way and the truth and the life.",
        "Therefore do not worry about tomorrow, for tomorrow will worry about itself.",
        "Come to me, all you who are weary and burdened, and I will give you rest.",
        "Rejoice always, pray continually, give thanks in all circumstances.",
        "The Lord your God is with you, the Mighty Warrior who saves.",
        "Have I not commanded you? Be strong and courageous.",
        "In the beginning was the Word, and the Word was with God, and the Word was God.",
        "Greater love has no one than this: to lay down one's life for one's friends.",
        "But seek first his kingdom and his righteousness, and all these things will be given to you."
    };

    private static final String[] REFERENCES = {
        "John 3:16",
        "Philippians 4:13",
        "Psalm 23:1",
        "Proverbs 3:5",
        "Psalm 46:10",
        "Psalm 27:1",
        "Romans 8:28",
        "1 Peter 5:7",
        "John 14:27",
        "Proverbs 18:10",
        "Isaiah 40:31",
        "Philippians 4:6",
        "Psalm 34:18",
        "Jeremiah 29:11",
        "1 Corinthians 13:4",
        "John 14:6",
        "Matthew 6:34",
        "Matthew 11:28",
        "1 Thessalonians 5:16-18",
        "Zephaniah 3:17",
        "Joshua 1:9",
        "John 1:1",
        "John 15:13",
        "Matthew 6:33"
    };

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId);
        }
        scheduleHourlyUpdate(context);
    }

    @Override
    public void onEnabled(Context context) {
        scheduleHourlyUpdate(context);
    }

    @Override
    public void onDisabled(Context context) {
        cancelHourlyUpdate(context);
    }

    static void updateAppWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {
        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_layout);

        // Get current time
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        String currentTime = timeFormat.format(Calendar.getInstance().getTime());
        views.setTextViewText(R.id.timeText, currentTime);

        // Get verse based on current hour
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
        int verseIndex = hour % VERSES.length;

        views.setTextViewText(R.id.verseText, VERSES[verseIndex]);
        views.setTextViewText(R.id.verseReference, REFERENCES[verseIndex]);

        appWidgetManager.updateAppWidget(appWidgetId, views);
    }

    private void scheduleHourlyUpdate(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(context, VerseUpdateReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
            context, 
            0, 
            intent, 
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        // Schedule for next hour
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.add(Calendar.HOUR_OF_DAY, 1);

        if (alarmManager != null) {
            alarmManager.setRepeating(
                AlarmManager.RTC,
                calendar.getTimeInMillis(),
                AlarmManager.INTERVAL_HOUR,
                pendingIntent
            );
        }
    }

    private void cancelHourlyUpdate(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(context, VerseUpdateReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
            context, 
            0, 
            intent, 
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        if (alarmManager != null) {
            alarmManager.cancel(pendingIntent);
        }
    }
}
