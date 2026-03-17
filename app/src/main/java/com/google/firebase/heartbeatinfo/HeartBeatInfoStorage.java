package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
class HeartBeatInfoStorage {
    private static final String GLOBAL = "fire-global";
    private static final String HEARTBEAT_PREFERENCES_NAME = "FirebaseHeartBeat";
    private static final int HEART_BEAT_COUNT_LIMIT = 30;
    private static final String HEART_BEAT_COUNT_TAG = "fire-count";
    private static final String LAST_STORED_DATE = "last-used-date";
    private static final String PREFERENCES_NAME = "FirebaseAppHeartBeat";
    private static HeartBeatInfoStorage instance;
    private final SharedPreferences firebaseSharedPreferences;

    public HeartBeatInfoStorage(Context context, String str) {
        StringBuilder sb = new StringBuilder(HEARTBEAT_PREFERENCES_NAME);
        sb.append(str);
        this.firebaseSharedPreferences = context.getSharedPreferences(sb.toString(), 0);
    }

    HeartBeatInfoStorage(SharedPreferences sharedPreferences) {
        this.firebaseSharedPreferences = sharedPreferences;
    }

    int getHeartBeatCount() {
        return (int) this.firebaseSharedPreferences.getLong(HEART_BEAT_COUNT_TAG, 0L);
    }

    void deleteAllHeartBeats() {
        synchronized (this) {
            SharedPreferences.Editor editorEdit = this.firebaseSharedPreferences.edit();
            for (Map.Entry<String, ?> entry : this.firebaseSharedPreferences.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    editorEdit.remove(entry.getKey());
                }
            }
            editorEdit.remove(HEART_BEAT_COUNT_TAG);
            editorEdit.commit();
        }
    }

    List<HeartBeatResult> getAllHeartBeats() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.firebaseSharedPreferences.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    arrayList.add(HeartBeatResult.create(entry.getKey(), new ArrayList((Set) entry.getValue())));
                }
            }
            updateGlobalHeartBeat(System.currentTimeMillis());
        }
        return arrayList;
    }

    private String getStoredUserAgentString(String str) {
        synchronized (this) {
            for (Map.Entry<String, ?> entry : this.firebaseSharedPreferences.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Iterator it = ((Set) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        if (str.equals((String) it.next())) {
                            return entry.getKey();
                        }
                    }
                }
            }
            return null;
        }
    }

    private void updateStoredUserAgent(String str, String str2) {
        synchronized (this) {
            removeStoredDate(str2);
            HashSet hashSet = new HashSet(this.firebaseSharedPreferences.getStringSet(str, new HashSet()));
            hashSet.add(str2);
            this.firebaseSharedPreferences.edit().putStringSet(str, hashSet).commit();
        }
    }

    private void removeStoredDate(String str) {
        synchronized (this) {
            String storedUserAgentString = getStoredUserAgentString(str);
            if (storedUserAgentString == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.firebaseSharedPreferences.getStringSet(storedUserAgentString, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.firebaseSharedPreferences.edit().remove(storedUserAgentString).commit();
            } else {
                this.firebaseSharedPreferences.edit().putStringSet(storedUserAgentString, hashSet).commit();
            }
        }
    }

    void postHeartBeatCleanUp() {
        synchronized (this) {
            String formattedDate = getFormattedDate(System.currentTimeMillis());
            this.firebaseSharedPreferences.edit().putString(LAST_STORED_DATE, formattedDate).commit();
            removeStoredDate(formattedDate);
        }
    }

    private String getFormattedDate(long j) {
        synchronized (this) {
            if (Build.VERSION.SDK_INT < 26) {
                return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j));
            }
            return new Date(j).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
    }

    void storeHeartBeat(long j, String str) {
        synchronized (this) {
            String formattedDate = getFormattedDate(j);
            if (this.firebaseSharedPreferences.getString(LAST_STORED_DATE, "").equals(formattedDate)) {
                String storedUserAgentString = getStoredUserAgentString(formattedDate);
                if (storedUserAgentString == null) {
                    return;
                }
                if (storedUserAgentString.equals(str)) {
                    return;
                }
                updateStoredUserAgent(str, formattedDate);
                return;
            }
            long j2 = this.firebaseSharedPreferences.getLong(HEART_BEAT_COUNT_TAG, 0L);
            if (j2 + 1 == 30) {
                cleanUpStoredHeartBeats();
                j2 = this.firebaseSharedPreferences.getLong(HEART_BEAT_COUNT_TAG, 0L);
            }
            HashSet hashSet = new HashSet(this.firebaseSharedPreferences.getStringSet(str, new HashSet()));
            hashSet.add(formattedDate);
            this.firebaseSharedPreferences.edit().putStringSet(str, hashSet).putLong(HEART_BEAT_COUNT_TAG, j2 + 1).putString(LAST_STORED_DATE, formattedDate).commit();
        }
    }

    private void cleanUpStoredHeartBeats() {
        synchronized (this) {
            long j = this.firebaseSharedPreferences.getLong(HEART_BEAT_COUNT_TAG, 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.firebaseSharedPreferences.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.firebaseSharedPreferences.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.firebaseSharedPreferences.edit().putStringSet(key, hashSet).putLong(HEART_BEAT_COUNT_TAG, j - 1).commit();
        }
    }

    long getLastGlobalHeartBeat() {
        long j;
        synchronized (this) {
            j = this.firebaseSharedPreferences.getLong(GLOBAL, -1L);
        }
        return j;
    }

    void updateGlobalHeartBeat(long j) {
        synchronized (this) {
            this.firebaseSharedPreferences.edit().putLong(GLOBAL, j).commit();
        }
    }

    boolean isSameDateUtc(long j, long j2) {
        boolean zEquals;
        synchronized (this) {
            zEquals = getFormattedDate(j).equals(getFormattedDate(j2));
        }
        return zEquals;
    }

    boolean shouldSendSdkHeartBeat(String str, long j) {
        synchronized (this) {
            if (this.firebaseSharedPreferences.contains(str)) {
                if (isSameDateUtc(this.firebaseSharedPreferences.getLong(str, -1L), j)) {
                    return false;
                }
                this.firebaseSharedPreferences.edit().putLong(str, j).commit();
                return true;
            }
            this.firebaseSharedPreferences.edit().putLong(str, j).commit();
            return true;
        }
    }

    boolean shouldSendGlobalHeartBeat(long j) {
        boolean zShouldSendSdkHeartBeat;
        synchronized (this) {
            zShouldSendSdkHeartBeat = shouldSendSdkHeartBeat(GLOBAL, j);
        }
        return zShouldSendSdkHeartBeat;
    }
}
