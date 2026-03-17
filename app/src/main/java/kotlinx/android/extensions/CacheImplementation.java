package kotlinx.android.extensions;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007"}, d2 = {"Lkotlinx/android/extensions/CacheImplementation;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CacheImplementation {
    public static final CacheImplementation ColorUtils;
    public static final CacheImplementation ColorUtilsCompanion;
    private static final /* synthetic */ CacheImplementation[] FlutterError;
    public static final CacheImplementation IsEnabledMessage;
    private static final /* synthetic */ EnumEntries IsEnabledMessageCompanion;
    private static final CacheImplementation Messages_gKt;

    private CacheImplementation(String str, int i) {
    }

    static {
        CacheImplementation cacheImplementation = new CacheImplementation("SPARSE_ARRAY", 0);
        ColorUtils = cacheImplementation;
        CacheImplementation cacheImplementation2 = new CacheImplementation("HASH_MAP", 1);
        IsEnabledMessage = cacheImplementation2;
        CacheImplementation cacheImplementation3 = new CacheImplementation("NO_CACHE", 2);
        ColorUtilsCompanion = cacheImplementation3;
        CacheImplementation[] cacheImplementationArr = {cacheImplementation, cacheImplementation2, cacheImplementation3};
        FlutterError = cacheImplementationArr;
        IsEnabledMessageCompanion = EnumEntriesKt.enumEntries(cacheImplementationArr);
        INSTANCE = new Companion(null);
        Messages_gKt = cacheImplementation2;
    }

    public static CacheImplementation valueOf(String str) {
        return (CacheImplementation) Enum.valueOf(CacheImplementation.class, str);
    }

    public static CacheImplementation[] values() {
        return (CacheImplementation[]) FlutterError.clone();
    }
}
