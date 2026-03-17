package x;

import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import br.com.xpinc.xmd.XMD;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class e2 extends Lambda implements Function0<w1> {
    public final /* synthetic */ f2 ColorUtils;
    private static final byte[] $$a = {49, 126, -32, 82};
    private static final int $$b = 207;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int FlutterError = -1358414489;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, short r7, byte r8) {
        /*
            int r6 = r6 + 4
            int r8 = r8 * 4
            int r8 = r8 + 70
            int r7 = r7 * 4
            int r0 = 1 - r7
            byte[] r1 = x.e2.$$a
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2d
        L17:
            r3 = r2
        L18:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L27:
            r3 = r1[r6]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r5
        L2d:
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: x.e2.$$c(int, short, byte):java.lang.String");
    }

    @Override // kotlin.jvm.functions.Function0
    public final w1 invoke() {
        a aVar;
        a aVar2;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            XMD.Environment environment = this.ColorUtils.IsEnabledMessageCompanion;
            XMD.Environment environment2 = XMD.Environment.IsEnabledMessage;
            throw null;
        }
        XMD.Environment environment3 = this.ColorUtils.IsEnabledMessageCompanion;
        XMD.Environment environment4 = XMD.Environment.IsEnabledMessage;
        if (environment3 == environment4) {
            Object[] objArr = new Object[1];
            a(false, TextUtils.indexOf("", "", 0) + 136, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 71, new char[]{5, 65531, 5, 0, 65531, '\b', '\b', 65531, '\b', 65531, 5, 7, 65531, 0, 0, 3, 65531, 1, 5, 65531, 5, 0, 65531, 1, 0, 65531, 5, 5, 65531, 0, 1, 0, 65531, 0, '\b', 65531, 0, 65535, 1, 65531, 2, 65531, 1, 2, 65531, 7, 3, 65531, 6, 6, 65531, '\b', 7, 65531, 7, 0, 65531, 4, '\b', 65531, 4, 0, 65531, 5, 5, 65531, 1, 65535, 65531, '\b', 7, 0, 0, 0, 65531, '\b', '\b', 65531, 2, 3, 65531, 0, 7, 65531, 3, 6, 65531, 0, 5, 65531, 1, 7, 65531, 0, 3, 65531, 6, 3, 65531, 7, 7, 65531, 2, 65535, 65531, 3, 6, 65531, 1, 1, 65531, 0, 65535, 1, 65531, 6, 1, 65531, 0, 0, 0, 65531, 7, 4, 65531, 0, 0, 1, 65531, 0, '\b', 65531, 0, 65535, '\b', 65531}, KeyEvent.normalizeMetaState(0) + 92, objArr);
            aVar = new a(((String) objArr[0]).intern(), "あ");
            int i3 = ColorUtilsCompanion + 5;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            Object[] objArr2 = new Object[1];
            a(false, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + TsExtractor.TS_STREAM_TYPE_DTS, 104 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), new char[]{3, 65531, 4, 3, 65531, 0, '\b', 65531, 5, 4, 65531, 0, 1, 65531, 4, 4, 65531, 2, 7, 65531, 4, 3, 65531, 3, 1, 65531, 2, 1, 65531, 2, 2, 65531, 5, 4, 65531, 0, 0, '\b', 65531, 6, 3, 65531, 0, 65535, 3, 65531, 7, 65531, 3, 5, 65531, 0, 65535, 65531, 0, '\b', 65531, 5, 7, 65531, 1, 5, 65531, 6, 65535, 65531, 2, 1, 65531, 0, 0, 5, 65531, 3, 3, 65531, 6, 3, 65531, 1, 5, 65531, 0, 1, 65535, 65531, 7, 0, 65531, 4, 5, 65531, '\b', 5, 65531, 6, 2, 65531, 6, 1, 65531, 0, 65535, 0, '\b', 5, 65531, 0, 1, 65535, 65531, 3, 6, 65531, 1, '\b', 65531, 0, '\b', 65531, 1, '\b', 65531, 0, 6, 65531, 0, 1, 0, 65531, 5, 1, 65531, 5, 5, 65531, 0, 65535}, 93 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr2);
            aVar = new a(((String) objArr2[0]).intern(), "ㅊ");
        }
        l1 l1Var = new l1(aVar);
        if (this.ColorUtils.IsEnabledMessageCompanion == environment4) {
            Object[] objArr3 = new Object[1];
            a(false, TextUtils.indexOf("", "", 0, 0) + 136, ((byte) KeyEvent.getModifierMetaStateMask()) + 72, new char[]{5, 65531, 5, 0, 65531, '\b', '\b', 65531, '\b', 65531, 5, 7, 65531, 0, 0, 3, 65531, 1, 5, 65531, 5, 0, 65531, 1, 0, 65531, 5, 5, 65531, 0, 1, 0, 65531, 0, '\b', 65531, 0, 65535, 1, 65531, 2, 65531, 1, 2, 65531, 7, 3, 65531, 6, 6, 65531, '\b', 7, 65531, 7, 0, 65531, 4, '\b', 65531, 4, 0, 65531, 5, 5, 65531, 1, 65535, 65531, '\b', 7, 0, 0, 0, 65531, '\b', '\b', 65531, 2, 3, 65531, 0, 7, 65531, 3, 6, 65531, 0, 5, 65531, 1, 7, 65531, 0, 3, 65531, 6, 3, 65531, 7, 7, 65531, 2, 65535, 65531, 3, 6, 65531, 1, 1, 65531, 0, 65535, 1, 65531, 6, 1, 65531, 0, 0, 0, 65531, 7, 4, 65531, 0, 0, 1, 65531, 0, '\b', 65531, 0, 65535, '\b', 65531}, ((Process.getThreadPriority(0) + 20) >> 6) + 92, objArr3);
            aVar2 = new a(((String) objArr3[0]).intern(), "あ");
            int i5 = ColorUtilsCompanion + 5;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            Object[] objArr4 = new Object[1];
            a(false, 138 - View.resolveSizeAndState(0, 0, 0), KeyEvent.getDeadChar(0, 0) + 104, new char[]{3, 65531, 4, 3, 65531, 0, '\b', 65531, 5, 4, 65531, 0, 1, 65531, 4, 4, 65531, 2, 7, 65531, 4, 3, 65531, 3, 1, 65531, 2, 1, 65531, 2, 2, 65531, 5, 4, 65531, 0, 0, '\b', 65531, 6, 3, 65531, 0, 65535, 3, 65531, 7, 65531, 3, 5, 65531, 0, 65535, 65531, 0, '\b', 65531, 5, 7, 65531, 1, 5, 65531, 6, 65535, 65531, 2, 1, 65531, 0, 0, 5, 65531, 3, 3, 65531, 6, 3, 65531, 1, 5, 65531, 0, 1, 65535, 65531, 7, 0, 65531, 4, 5, 65531, '\b', 5, 65531, 6, 2, 65531, 6, 1, 65531, 0, 65535, 0, '\b', 5, 65531, 0, 1, 65535, 65531, 3, 6, 65531, 1, '\b', 65531, 0, '\b', 65531, 1, '\b', 65531, 0, 6, 65531, 0, 1, 0, 65531, 5, 1, 65531, 5, 5, 65531, 0, 65535}, 92 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr4);
            aVar2 = new a(((String) objArr4[0]).intern(), "ㅊ");
        }
        return new w1(l1Var, new z1(aVar2), new d2(new l2()));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(boolean r22, int r23, int r24, char[] r25, int r26, java.lang.Object[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x.e2.a(boolean, int, int, char[], int, java.lang.Object[]):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(f2 f2Var) {
        super(0);
        this.ColorUtils = f2Var;
    }
}
