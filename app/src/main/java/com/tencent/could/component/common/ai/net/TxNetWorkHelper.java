package com.tencent.could.component.common.ai.net;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.cloud.ai.network.helper.AiOkHttpHelper;
import com.tencent.cloud.ai.network.helper.NetworkLogger;
import com.tencent.cloud.ai.network.helper.NetworkLoggerCallBack;
import com.tencent.could.component.common.ai.eventreport.api.EventReportConfig;
import com.tencent.could.component.common.ai.utils.ThreadPoolUtil;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class TxNetWorkHelper {
    public volatile Map<String, DnsCacheInfo> a;
    public NetWorkLoggerCallBack c;
    public LOG_LEVEL d = LOG_LEVEL.LEVEL_VERBOSE;
    public volatile Set<String> b = new HashSet();

    /* JADX INFO: renamed from: com.tencent.could.component.common.ai.net.TxNetWorkHelper$3, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LOG_LEVEL.values().length];
            a = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[4] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[5] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[3] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public enum LOG_LEVEL {
        LEVEL_VERBOSE,
        LEVEL_DEBUG,
        LEVEL_INFO,
        LEVEL_WARN,
        LEVEL_ERROR,
        LEVEL_NONE
    }

    public static final class TxNetWorkHelperHolder {
        public static final TxNetWorkHelper a = new TxNetWorkHelper();
    }

    public static void a(TxNetWorkHelper txNetWorkHelper, Context context, String str, String str2, long j) {
        if (txNetWorkHelper.a == null) {
            txNetWorkHelper.a = new HashMap();
        }
        txNetWorkHelper.a.put(str, new DnsCacheInfo(str, str2, j));
        if (context != null) {
            context.getSharedPreferences("txy_comoon_share_data", 0).edit().putString(str, str2).apply();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("_time");
        String string = sb.toString();
        if (context != null) {
            context.getSharedPreferences("txy_comoon_share_data", 0).edit().putLong(string, j).apply();
        }
    }

    public static TxNetWorkHelper getInstance() {
        return TxNetWorkHelperHolder.a;
    }

    public void checkHostName(final Context context, final String str, final boolean z) {
        ThreadPoolUtil.getInstance().addWork(new Runnable() { // from class: com.tencent.could.component.common.ai.net.TxNetWorkHelper.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (TxNetWorkHelper.a(TxNetWorkHelper.this, context, str) || z) {
                        if (!TxNetWorkHelper.this.b.contains(str)) {
                            TxNetWorkHelper.this.b.add(str);
                        }
                        DnsResolver dnsResolver = new DnsResolver(str);
                        Thread thread = new Thread(dnsResolver);
                        thread.start();
                        thread.join(5000L);
                        if (TxNetWorkHelper.this.b.contains(str)) {
                            TxNetWorkHelper.this.b.remove(str);
                        }
                        InetAddress hasAddress = dnsResolver.getHasAddress();
                        if (hasAddress == null) {
                            TxNetWorkHelper.a(TxNetWorkHelper.this, context, str, "", 0L);
                        } else {
                            TxNetWorkHelper.a(TxNetWorkHelper.this, context, str, hasAddress.getHostAddress(), System.currentTimeMillis());
                        }
                    }
                } catch (Exception e) {
                    TxNetWorkHelper txNetWorkHelper = TxNetWorkHelper.this;
                    StringBuilder sb = new StringBuilder("checkHostName, error: ");
                    sb.append(e.getLocalizedMessage());
                    txNetWorkHelper.logError("TxNetWorkHelper", sb.toString());
                }
            }
        });
    }

    public void logDebug(String str, String str2) {
        if (this.c == null || LOG_LEVEL.LEVEL_DEBUG.compareTo(this.d) < 0) {
            return;
        }
        this.c.logger(str, str2);
    }

    public void logError(String str, String str2) {
        if (this.c == null || LOG_LEVEL.LEVEL_ERROR.compareTo(this.d) < 0) {
            return;
        }
        this.c.logger(str, str2);
    }

    public void setAiNetWorkLevel(LOG_LEVEL log_level) {
        NetworkLogger.LOG_LEVEL log_level2 = NetworkLogger.LOG_LEVEL.LEVEL_VERBOSE;
        int iOrdinal = log_level.ordinal();
        if (iOrdinal == 0) {
            log_level2 = NetworkLogger.LOG_LEVEL.LEVEL_VERBOSE;
        } else if (iOrdinal == 1) {
            log_level2 = NetworkLogger.LOG_LEVEL.LEVEL_DEBUG;
        } else if (iOrdinal == 2) {
            log_level2 = NetworkLogger.LOG_LEVEL.LEVEL_INFO;
        } else if (iOrdinal == 3) {
            log_level2 = NetworkLogger.LOG_LEVEL.LEVEL_WARN;
        } else if (iOrdinal == 4) {
            log_level2 = NetworkLogger.LOG_LEVEL.LEVEL_ERROR;
        } else if (iOrdinal == 5) {
            log_level2 = NetworkLogger.LOG_LEVEL.LEVEL_NONE;
        }
        AiOkHttpHelper.IsEnabledMessageCompanion();
        AiOkHttpHelper.IsEnabledMessage(log_level2);
    }

    public void setLoggerCallBack(NetWorkLoggerCallBack netWorkLoggerCallBack) {
        setLoggerCallBack(netWorkLoggerCallBack, this.d);
    }

    public String getHostNameCurrentIp(Context context, String str) {
        DnsCacheInfo dnsCacheInfo;
        if (this.a != null && (dnsCacheInfo = this.a.get(str)) != null && System.currentTimeMillis() - dnsCacheInfo.getRefreshTime() < 86400000) {
            TxNetWorkHelper txNetWorkHelper = getInstance();
            StringBuilder sb = new StringBuilder("get hostName use cache: ");
            sb.append(dnsCacheInfo.getIp());
            txNetWorkHelper.logError("TxNetWorkHelper", sb.toString());
            return dnsCacheInfo.getIp();
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append("_time");
            long j = context != null ? context.getSharedPreferences("txy_comoon_share_data", 0).getLong(sb2.toString(), 0L) : 0L;
            if (System.currentTimeMillis() - j > 86400000) {
                if (this.b.contains(str)) {
                    getInstance().logError("TxNetWorkHelper", "do not need update dns!");
                } else {
                    getInstance().logError("TxNetWorkHelper", "need update dns!");
                    checkHostName(context, str, false);
                }
                return "";
            }
            String string = context == null ? EventReportConfig.STRING_INIT : context.getSharedPreferences("txy_comoon_share_data", 0).getString(str, EventReportConfig.STRING_INIT);
            if (!TextUtils.isEmpty(string)) {
                if (this.a == null) {
                    this.a = new HashMap();
                }
                this.a.put(str, new DnsCacheInfo(str, string, j));
            }
            return string;
        } catch (Exception e) {
            e.getLocalizedMessage();
            return "";
        }
    }

    public void release() {
        if (this.c != null) {
            this.c = null;
        }
        AiOkHttpHelper aiOkHttpHelperIsEnabledMessageCompanion = AiOkHttpHelper.IsEnabledMessageCompanion();
        if (aiOkHttpHelperIsEnabledMessageCompanion.IsEnabledMessage != null) {
            aiOkHttpHelperIsEnabledMessageCompanion.IsEnabledMessage = null;
        }
    }

    public void setLoggerCallBack(final NetWorkLoggerCallBack netWorkLoggerCallBack, LOG_LEVEL log_level) {
        this.c = netWorkLoggerCallBack;
        this.d = log_level;
        AiOkHttpHelper.IsEnabledMessageCompanion().ColorUtilsCompanion = new NetworkLoggerCallBack(this) { // from class: com.tencent.could.component.common.ai.net.TxNetWorkHelper.1
            @Override // com.tencent.cloud.ai.network.helper.NetworkLoggerCallBack
            public void logger(String str, String str2) {
                NetWorkLoggerCallBack netWorkLoggerCallBack2 = netWorkLoggerCallBack;
                if (netWorkLoggerCallBack2 != null) {
                    netWorkLoggerCallBack2.logger(str, str2);
                }
            }
        };
    }

    public static boolean a(TxNetWorkHelper txNetWorkHelper, Context context, String str) {
        String string;
        DnsCacheInfo dnsCacheInfo;
        if (txNetWorkHelper.a == null || (dnsCacheInfo = txNetWorkHelper.a.get(str)) == null) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append("_time");
                long j = context != null ? context.getSharedPreferences("txy_comoon_share_data", 0).getLong(sb.toString(), 0L) : 0L;
                if (System.currentTimeMillis() - j > 86400000) {
                    getInstance().logError("TxNetWorkHelper", "isHostNameIpTimeOut is timeout");
                } else {
                    if (context == null) {
                        string = EventReportConfig.STRING_INIT;
                    } else {
                        string = context.getSharedPreferences("txy_comoon_share_data", 0).getString(str, EventReportConfig.STRING_INIT);
                    }
                    if (TextUtils.isEmpty(string)) {
                        return false;
                    }
                    if (txNetWorkHelper.a == null) {
                        txNetWorkHelper.a = new HashMap();
                    }
                    txNetWorkHelper.a.put(str, new DnsCacheInfo(str, string, j));
                    return false;
                }
            } catch (Exception e) {
                TxNetWorkHelper txNetWorkHelper2 = getInstance();
                StringBuilder sb2 = new StringBuilder("isHostNameIpTimeOut e: ");
                sb2.append(e.getLocalizedMessage());
                txNetWorkHelper2.logError("TxNetWorkHelper", sb2.toString());
            }
        } else {
            if (System.currentTimeMillis() - dnsCacheInfo.getRefreshTime() <= 86400000) {
                return false;
            }
            getInstance().logError("TxNetWorkHelper", "isHostNameIpTimeOut is timeout in cache");
        }
        return true;
    }
}
