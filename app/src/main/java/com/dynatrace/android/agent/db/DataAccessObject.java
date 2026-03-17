package com.dynatrace.android.agent.db;

import android.content.Context;
import android.database.Cursor;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.BasicSegment;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.comm.MonitoringDataPacket;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class DataAccessObject {
    private static final String TAG = Global.LOG_PREFIX + "DataAccessObject";
    private final EventsDbHelper eventsHelper;
    private final ParmDbHelper parmHelper;

    public DataAccessObject(Context context) {
        this(new EventsDbHelper(context), new ParmDbHelper(context));
    }

    public DataAccessObject(EventsDbHelper eventsDbHelper, ParmDbHelper parmDbHelper) {
        this.eventsHelper = eventsDbHelper;
        this.parmHelper = parmDbHelper;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x001f, code lost:
    
        r3.eventsHelper.deleteEventsByEventId(com.dynatrace.android.agent.db.EventsDbHelper.CRASH_EVENT_ID, r5.getMaxCachedCrashesCount());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void insertBatchEvents(java.util.LinkedList<com.dynatrace.android.agent.db.DatabaseWriteQueue.DatabaseRecord> r4, com.dynatrace.android.agent.conf.ServerConfiguration r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            com.dynatrace.android.agent.db.EventsDbHelper r0 = r3.eventsHelper     // Catch: java.lang.Throwable -> L3d
            r0.insertBatch(r4)     // Catch: java.lang.Throwable -> L3d
            boolean r0 = r5.isCachingCrashes()     // Catch: java.lang.Throwable -> L3d
            if (r0 == 0) goto L3b
            r0 = 0
        Ld:
            int r1 = r4.size()     // Catch: java.lang.Throwable -> L3d
            if (r0 >= r1) goto L3b
            java.lang.Object r1 = r4.get(r0)     // Catch: java.lang.Throwable -> L3d
            com.dynatrace.android.agent.db.DatabaseWriteQueue$DatabaseRecord r1 = (com.dynatrace.android.agent.db.DatabaseWriteQueue.DatabaseRecord) r1     // Catch: java.lang.Throwable -> L3d
            int r1 = r1.eventId     // Catch: java.lang.Throwable -> L3d
            int r2 = com.dynatrace.android.agent.db.EventsDbHelper.CRASH_EVENT_ID     // Catch: java.lang.Throwable -> L3d
            if (r1 != r2) goto L38
            com.dynatrace.android.agent.db.EventsDbHelper r4 = r3.eventsHelper     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L3d
            int r0 = com.dynatrace.android.agent.db.EventsDbHelper.CRASH_EVENT_ID     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L3d
            int r5 = r5.getMaxCachedCrashesCount()     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L3d
            r4.deleteEventsByEventId(r0, r5)     // Catch: java.lang.Exception -> L2b java.lang.Throwable -> L3d
            goto L3b
        L2b:
            r4 = move-exception
            boolean r5 = com.dynatrace.android.agent.Global.DEBUG     // Catch: java.lang.Throwable -> L3d
            if (r5 == 0) goto L3b
            java.lang.String r5 = com.dynatrace.android.agent.db.DataAccessObject.TAG     // Catch: java.lang.Throwable -> L3d
            java.lang.String r0 = "Database error."
            com.dynatrace.android.agent.util.Utility.zlogD(r5, r0, r4)     // Catch: java.lang.Throwable -> L3d
            goto L3b
        L38:
            int r0 = r0 + 1
            goto Ld
        L3b:
            monitor-exit(r3)
            return
        L3d:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dynatrace.android.agent.db.DataAccessObject.insertBatchEvents(java.util.LinkedList, com.dynatrace.android.agent.conf.ServerConfiguration):void");
    }

    public void deleteEventsFromVisit(long j, long j2) {
        synchronized (this) {
            try {
                this.eventsHelper.deleteEventsFromVisit(j, j2);
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogD(TAG, Global.DB_ERROR, e);
                }
            }
        }
    }

    public void deleteEventsWithMismatchAppId(String str) {
        synchronized (this) {
            try {
                this.eventsHelper.deleteEventsWithMismatchAppId(str);
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogD(TAG, Global.DB_ERROR, e);
                }
            }
        }
    }

    public void deleteSentEvents(MonitoringDataEntity monitoringDataEntity) {
        synchronized (this) {
            try {
                this.eventsHelper.deleteSentEvents(monitoringDataEntity.visitorId, monitoringDataEntity.sessionId, monitoringDataEntity.sequenceNumber, monitoringDataEntity.serverId, monitoringDataEntity.lastRowId);
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogD(TAG, Global.DB_ERROR, e);
                }
            }
        }
    }

    public void deleteOldEvents(long j, boolean z) {
        synchronized (this) {
            try {
                this.eventsHelper.deleteEventsByDate(j - 540000, z);
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogE(TAG, Global.DB_ERROR, e);
                }
            }
        }
    }

    public void deleteOldCrashes(int i) {
        synchronized (this) {
            try {
                this.eventsHelper.deleteEventsByEventId(EventsDbHelper.CRASH_EVENT_ID, i);
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogE(TAG, Global.DB_ERROR, e);
                }
            }
        }
    }

    public boolean deleteAllEvents() {
        try {
            return this.eventsHelper.deleteAllEvents();
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(TAG, Global.DB_ERROR, e);
            }
            return false;
        }
    }

    public MonitoringDataEntity fetchEvents(long j, BasicSegment.UpdatableDataGenerator updatableDataGenerator, long j2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j3;
        long j4;
        long j5;
        String str;
        boolean z;
        String string;
        Cursor cursorFetchEvents = this.eventsHelper.fetchEvents();
        if (cursorFetchEvents == null) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "null cursor for fetchEvents");
            }
            return null;
        }
        if (!cursorFetchEvents.moveToFirst()) {
            cursorFetchEvents.close();
            return null;
        }
        int columnIndexOrThrow = cursorFetchEvents.getColumnIndexOrThrow("id");
        int columnIndexOrThrow2 = cursorFetchEvents.getColumnIndexOrThrow("visitor_id");
        int columnIndexOrThrow3 = cursorFetchEvents.getColumnIndexOrThrow("session_id");
        int columnIndexOrThrow4 = cursorFetchEvents.getColumnIndexOrThrow("sequence_nr");
        int columnIndexOrThrow5 = cursorFetchEvents.getColumnIndexOrThrow("basic_segment");
        int columnIndexOrThrow6 = cursorFetchEvents.getColumnIndexOrThrow("event_segment");
        int columnIndexOrThrow7 = cursorFetchEvents.getColumnIndexOrThrow("event_id");
        int columnIndexOrThrow8 = cursorFetchEvents.getColumnIndexOrThrow("session_start");
        cursorFetchEvents.getColumnIndexOrThrow("event_start");
        int columnIndexOrThrow9 = cursorFetchEvents.getColumnIndexOrThrow("multiplicity");
        int columnIndexOrThrow10 = cursorFetchEvents.getColumnIndexOrThrow("server_id");
        int columnIndexOrThrow11 = cursorFetchEvents.getColumnIndexOrThrow("sr_param");
        ArrayList arrayList = new ArrayList();
        long j6 = 0;
        String str2 = null;
        long j7 = -1;
        int i7 = 0;
        int i8 = 0;
        int length = 0;
        long j8 = 0;
        while (true) {
            long j9 = cursorFetchEvents.getLong(columnIndexOrThrow2);
            long j10 = cursorFetchEvents.getLong(columnIndexOrThrow3);
            int i9 = cursorFetchEvents.getInt(columnIndexOrThrow4);
            int i10 = columnIndexOrThrow2;
            String string2 = cursorFetchEvents.getString(columnIndexOrThrow6);
            cursorFetchEvents.getInt(columnIndexOrThrow7);
            int i11 = columnIndexOrThrow3;
            int i12 = cursorFetchEvents.getInt(columnIndexOrThrow10);
            if (str2 == null) {
                StringBuilder sb = new StringBuilder();
                sb.append(cursorFetchEvents.getString(columnIndexOrThrow5));
                i = columnIndexOrThrow4;
                i2 = columnIndexOrThrow5;
                long j11 = cursorFetchEvents.getLong(columnIndexOrThrow8);
                int i13 = cursorFetchEvents.getInt(columnIndexOrThrow9);
                if (cursorFetchEvents.isNull(columnIndexOrThrow11)) {
                    i3 = columnIndexOrThrow6;
                    i4 = columnIndexOrThrow7;
                    string = null;
                } else {
                    i3 = columnIndexOrThrow6;
                    i4 = columnIndexOrThrow7;
                    string = cursorFetchEvents.getString(columnIndexOrThrow11);
                }
                sb.append(updatableDataGenerator.generateUpdatableData(j11, i13, string));
                String string3 = sb.toString();
                arrayList.add(string2);
                str2 = string3;
                i8 = i12;
                length = string3.length() + 1 + string2.length();
                j7 = cursorFetchEvents.getLong(columnIndexOrThrow);
                j6 = j9;
                j8 = j10;
                i7 = i9;
            } else {
                i = columnIndexOrThrow4;
                i2 = columnIndexOrThrow5;
                i3 = columnIndexOrThrow6;
                i4 = columnIndexOrThrow7;
                int length2 = length + 1 + string2.length();
                if (j6 != j9 || j8 != j10 || i7 != i9 || i8 != i12 || length2 > j) {
                    break;
                }
                arrayList.add(string2);
                j7 = cursorFetchEvents.getLong(columnIndexOrThrow);
                length = length2;
            }
            if (!cursorFetchEvents.moveToNext()) {
                i5 = i7;
                i6 = i8;
                j3 = j6;
                j4 = j8;
                j5 = j7;
                str = str2;
                z = true;
                break;
            }
            columnIndexOrThrow2 = i10;
            columnIndexOrThrow3 = i11;
            columnIndexOrThrow4 = i;
            columnIndexOrThrow5 = i2;
            columnIndexOrThrow6 = i3;
            columnIndexOrThrow7 = i4;
        }
        i5 = i7;
        i6 = i8;
        j3 = j6;
        j4 = j8;
        j5 = j7;
        str = str2;
        z = false;
        cursorFetchEvents.close();
        return new MonitoringDataEntity(j3, j4, i5, i6, j5, new MonitoringDataPacket(str, arrayList), z);
    }

    public long updateSessionId() {
        try {
            synchronized (this.parmHelper) {
                Long lFetchSessionId = this.parmHelper.fetchSessionId();
                if (lFetchSessionId == null) {
                    return -1L;
                }
                long jLongValue = lFetchSessionId.longValue() + 1;
                this.parmHelper.updateSessionId(jLongValue);
                return jLongValue;
            }
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(TAG, Global.DB_ERROR, e);
            }
            return -1L;
        }
    }

    public long getVisitorId() {
        try {
            Long lFetchVisitorId = this.parmHelper.fetchVisitorId();
            if (lFetchVisitorId == null) {
                this.parmHelper.createMainRow();
            } else if (lFetchVisitorId.longValue() != 0) {
                return lFetchVisitorId.longValue();
            }
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(TAG, Global.DB_ERROR, e);
            }
        }
        long jGenerateVisitorId = generateVisitorId();
        try {
            AdkSettings.getInstance().setNewVisitorSent(false);
            this.parmHelper.updateVisitorId(jGenerateVisitorId);
        } catch (Exception e2) {
            if (Global.DEBUG) {
                Utility.zlogE(TAG, Global.DB_ERROR, e2);
            }
        }
        return jGenerateVisitorId;
    }

    public long generateVisitorId() {
        long jLongValue = 0;
        for (int i = 0; i < 3; i++) {
            jLongValue += Double.valueOf(Double.valueOf(Math.random()).doubleValue() * 65536.0d).longValue() << (i * 8);
        }
        return jLongValue;
    }

    public void deleteVisitorInformation() {
        try {
            this.parmHelper.resetMainRow();
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(TAG, Global.DB_ERROR, e);
            }
        }
    }

    public boolean updateSessionProperties(Session session) {
        boolean zUpdateSrAndMultiplicity;
        synchronized (this) {
            try {
                zUpdateSrAndMultiplicity = this.eventsHelper.updateSrAndMultiplicity(session);
            } catch (Exception e) {
                if (!Global.DEBUG) {
                    return false;
                }
                Utility.zlogE(TAG, "can't update multiplicity", e);
                return false;
            }
        }
        return zUpdateSrAndMultiplicity;
    }
}
