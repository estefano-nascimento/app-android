package kotlinx.serialization.json.internal;

import com.fasterxml.jackson.core.JsonPointer;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lkotlinx/serialization/json/internal/CharMappings;", "", "<init>", "()V", "", "ColorUtils", "[B", "IsEnabledMessageCompanion", "", "ColorUtilsCompanion", "[C", "IsEnabledMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CharMappings {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public static final char[] IsEnabledMessage;
    public static final CharMappings INSTANCE = new CharMappings();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public static final byte[] IsEnabledMessageCompanion = new byte[126];

    private CharMappings() {
    }

    static {
        char[] cArr = new char[117];
        IsEnabledMessage = cArr;
        cArr[98] = '\b';
        cArr[116] = '\t';
        cArr[110] = '\n';
        cArr[102] = '\f';
        cArr[114] = '\r';
        cArr[47] = JsonPointer.SEPARATOR;
        cArr[34] = '\"';
        cArr[92] = '\\';
        for (int i = 0; i < 33; i++) {
            IsEnabledMessageCompanion[i] = 127;
        }
        byte[] bArr = IsEnabledMessageCompanion;
        bArr[9] = 3;
        bArr[10] = 3;
        bArr[13] = 3;
        bArr[32] = 3;
        bArr[44] = 4;
        bArr[58] = 5;
        bArr[123] = 6;
        bArr[125] = 7;
        bArr[91] = 8;
        bArr[93] = 9;
        bArr[34] = 1;
        bArr[92] = 2;
    }
}
