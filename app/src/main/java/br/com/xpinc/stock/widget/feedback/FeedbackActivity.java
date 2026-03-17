package br.com.xpinc.stock.widget.feedback;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.rico.mobile.R;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.stock.widget.databinding.FeedbackActivityBinding;
import br.com.xpinc.stock.widget.feedback.model.FeedbackInfo;
import br.com.xpinc.stock.widget.feedback.p001enum.FeedbackCallback;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.mkv.DefaultEbmlReader;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.android.gms.wallet.WalletConstants;
import com.google.common.base.Ascii;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.pichillilorenzo.flutter_inappwebview_android.types.UserContentController;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o._CREATION;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u0003J\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u0003R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0016\u0010\u0013\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001e"}, d2 = {"Lbr/com/xpinc/stock/widget/feedback/FeedbackActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroid/content/Intent;", "startActivity", "(Landroid/content/Intent;)V", "finish", "", "ColorUtils", "Ljava/lang/String;", "FlutterError", "ToggleMessageCompanion", "ColorUtilsCompanion", "ToggleMessage", "", "Ljava/lang/Integer;", "WakelockPlusApiCompanion", "", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Ljava/util/List;", "Messages_gKt", "Lbr/com/xpinc/stock/widget/databinding/FeedbackActivityBinding;", "Lbr/com/xpinc/stock/widget/databinding/FeedbackActivityBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static char[] WakelockPlusApi;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public String FlutterError;
    public String ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public List<FeedbackInfo> Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Integer WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private FeedbackActivityBinding ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public String ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    public String IsEnabledMessageCompanion;
    private static final byte[] $$c = {121, 103, 41, 88};
    private static final int $$d = 32;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {110, -60, -37, -73, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 59;
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r5, byte r6, short r7) {
        /*
            int r7 = r7 * 3
            int r7 = 4 - r7
            byte[] r0 = br.com.xpinc.stock.widget.feedback.FeedbackActivity.$$c
            int r5 = r5 + 104
            int r6 = r6 * 3
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L17
            r5 = r6
            r3 = r7
            r4 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L25:
            r3 = r0[r7]
        L27:
            int r7 = r7 + 1
            int r5 = r5 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.feedback.FeedbackActivity.$$e(int, byte, short):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i6);
        int i9 = (~(i | i3)) | i8;
        int i10 = (~(i3 | (~i6))) | (~((~i) | i7)) | i8;
        int i11 = i7 | i | i6;
        int i12 = i + i6 + i2 + (1050315579 * i4) + (2086215248 * i5);
        int i13 = i12 * i12;
        int i14 = (i * (-1156115713)) + 1671168000 + ((-1156115713) * i6) + ((-1856302338) * i9) + (i10 * 1856302338) + (1856302338 * i11) + (700186624 * i2) + ((-1303117824) * i4) + (314572800 * i5) + (431423488 * i13);
        int i15 = ((i * (-961373039)) - 1316831794) + (i6 * (-961373039)) + (i9 * (-990)) + (i10 * 990) + (i11 * 990) + (i2 * (-961372049)) + (i4 * 755842709) + (i5 * (-1858722640)) + (i13 * (-2040987648));
        int i16 = i14 + (i15 * i15 * 1361641472);
        return i16 != 1 ? i16 != 2 ? IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            int r0 = 25 - r6
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r5 = r5 * 3
            int r5 = 37 - r5
            byte[] r1 = br.com.xpinc.stock.widget.feedback.FeedbackActivity.$$a
            byte[] r0 = new byte[r0]
            int r6 = 24 - r6
            r2 = 0
            if (r1 != 0) goto L17
            r7 = r5
            r3 = r6
            r4 = r2
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L27:
            r3 = r1[r5]
        L29:
            int r5 = r5 + 1
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.feedback.FeedbackActivity.a(short, byte, short, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xpinc.stock.widget.feedback.FeedbackActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jy\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u001c\b\u0002\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001bj\n\u0012\u0004\u0012\u00020\u001a\u0018\u0001`\u0019¢\u0006\u0002\u0010\u001cR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lbr/com/xpinc/stock/widget/feedback/FeedbackActivity$Companion;", "", "<init>", "()V", "CALLBACK", "", "PRIMARY_BUTTON_TEXT", "SECONDARY_BUTTON_TEXT", "TITLE_TEXT", "DESCRIPTION_TEXT", "TITLE_SCREEN_TEXT", "IMAGE_RESOURCE", "INFO_LIST", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "primaryButtonText", "secondaryButtonText", AlertTestTags.TITLE_TEXT, "descriptionText", "titleScreenText", "imageResource", "", "infoList", "Lkotlin/collections/ArrayList;", "Lbr/com/xpinc/stock/widget/feedback/model/FeedbackInfo;", "Ljava/util/ArrayList;", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/ArrayList;)Landroid/content/Intent;", "widget_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static /* synthetic */ Intent ColorUtilsCompanion(Context context, String str, String str2, String str3, String str4, Integer num, ArrayList arrayList, int i) {
            String str5;
            String str6;
            Integer num2;
            ArrayList arrayList2;
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 49;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Object obj = null;
            if ((i & 2) != 0) {
                int i6 = i3 + 97;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                str5 = null;
            } else {
                str5 = str;
            }
            String str7 = (i & 4) != 0 ? null : str2;
            String str8 = (i & 8) != 0 ? null : str3;
            if ((i & 16) != 0) {
                int i8 = i3 + 15;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                str6 = null;
            } else {
                str6 = str4;
            }
            if ((i & 64) != 0) {
                int i10 = i3 + 23;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                num2 = null;
            } else {
                num2 = num;
            }
            if ((i & 128) != 0) {
                int i12 = ColorUtils + 71;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
                arrayList2 = null;
            } else {
                arrayList2 = arrayList;
            }
            Intent intentFlutterError = FlutterError(context, str5, str7, str8, str6, null, num2, arrayList2);
            int i14 = ColorUtils + 123;
            FlutterError = i14 % 128;
            if (i14 % 2 == 0) {
                return intentFlutterError;
            }
            obj.hashCode();
            throw null;
        }

        private static Intent FlutterError(Context context, String str, String str2, String str3, String str4, String str5, Integer num, ArrayList<FeedbackInfo> arrayList) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intent intent = new Intent(context, (Class<?>) FeedbackActivity.class);
            intent.putExtra("primary_button_text", str);
            intent.putExtra("secondary_button_text", str2);
            intent.putExtra("title_text", str3);
            intent.putExtra("description_text", str4);
            intent.putExtra("title_screen_text", (String) null);
            intent.putExtra("image_resource", num);
            intent.putParcelableArrayListExtra("info_list", arrayList);
            int i2 = FlutterError + 97;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(boolean z, int[] iArr, byte[] bArr, Object[] objArr) throws Throwable {
        int i;
        int i2 = 2 % 2;
        _CREATION _creation = new _CREATION();
        int i3 = 0;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr = WakelockPlusApi;
        int i8 = 65428;
        if (cArr != null) {
            int i9 = $11 + 69;
            $10 = i9 % 128;
            int i10 = i9 % 2;
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i11 = 0;
            while (i11 < length) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i3] = Integer.valueOf(cArr[i11]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(515509154);
                    if (objColorUtils == null) {
                        byte b = (byte) i3;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (Drawable.resolveOpacity(i3, i3) + i8), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 3080, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 39, -452356506, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    cArr2[i11] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i11++;
                    i3 = 0;
                    i8 = 65428;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i4, cArr3, 0, i5);
        if (bArr != null) {
            int i12 = $10 + 103;
            $11 = i12 % 128;
            int i13 = i12 % 2;
            char[] cArr4 = new char[i5];
            _creation.FlutterError = 0;
            char c = 0;
            while (_creation.FlutterError < i5) {
                int i14 = $10 + 93;
                $11 = i14 % 128;
                if (i14 % 2 != 0 ? bArr[_creation.FlutterError] != 1 : bArr[_creation.FlutterError] != 1) {
                    int i15 = _creation.FlutterError;
                    Object[] objArr3 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1757979146);
                    if (objColorUtils2 == null) {
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.green(0), 220 - Color.green(0), 26 - TextUtils.indexOf((CharSequence) "", '0'), -1820639282, false, "f", new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i15] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                } else {
                    int i16 = _creation.FlutterError;
                    Object[] objArr4 = {Integer.valueOf(cArr3[_creation.FlutterError]), Integer.valueOf(c)};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(-1316338894);
                    if (objColorUtils3 == null) {
                        byte b3 = (byte) 1;
                        byte b4 = (byte) (b3 - 1);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getScrollBarSize() >> 8) + 981, 49 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 1245306614, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i16] = ((Character) ((Method) objColorUtils3).invoke(null, objArr4)).charValue();
                }
                c = cArr4[_creation.FlutterError];
                Object[] objArr5 = {_creation, _creation};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1513402235);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) 2;
                    byte b6 = (byte) (b5 - 2);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 65428), 3080 - (Process.myPid() >> 22), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 39, 1584975169, false, $$e(b5, b6, b6), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i7 > 0) {
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i17 = i5 - i7;
            System.arraycopy(cArr5, 0, cArr3, i17, i7);
            System.arraycopy(cArr5, i7, cArr3, 0, i17);
        } else {
            i = 0;
        }
        if (z) {
            char[] cArr6 = new char[i5];
            _creation.FlutterError = i;
            while (_creation.FlutterError < i5) {
                int i18 = $10 + 43;
                $11 = i18 % 128;
                int i19 = i18 % 2;
                cArr6[_creation.FlutterError] = cArr3[(i5 - _creation.FlutterError) - 1];
                _creation.FlutterError++;
                int i20 = $10 + 47;
                $11 = i20 % 128;
                if (i20 % 2 == 0) {
                    int i21 = 2 / 5;
                }
            }
            cArr3 = cArr6;
        }
        if (i6 > 0) {
            int i22 = $10 + 79;
            $11 = i22 % 128;
            int i23 = i22 % 2;
            int i24 = 0;
            while (true) {
                _creation.FlutterError = i24;
                if (_creation.FlutterError >= i5) {
                    break;
                }
                cArr3[_creation.FlutterError] = (char) (cArr3[_creation.FlutterError] - iArr[2]);
                i24 = _creation.FlutterError + 1;
            }
        }
        objArr[0] = new String(cArr3);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
            int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 873;
            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[34], bArr[15], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, modifierMetaStateMask, packedPositionGroup, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(false, new int[]{0, 22, 164, 1}, new byte[]{1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(false, new int[]{22, 15, 0, 11}, new byte[]{1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0, 0, 1, 1, 1}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 872;
            int threadPriority = 35 - ((Process.getThreadPriority(0) + 20) >> 6);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[29], bArr2[23], bArr2[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, absoluteGravity, threadPriority, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cBlue = (char) Color.blue(0);
                int packedPositionChild = 871 - ExpandableListView.getPackedPositionChild(0L);
                int windowTouchSlop = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[15], bArr3[7], bArr3[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, packedPositionChild, windowTouchSlop, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i2 = ((int[]) objArr7[2])[0];
            int i3 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(8) + 1845507582;
            int i4 = ~iCodePointAt;
            int i5 = 474610884 + (((~(i4 | 114241700)) | (~((-1041348833) | i4)) | 940607552) * 464) + (((-100741281) | iCodePointAt) * (-464)) + (((~(iCodePointAt | 114241700)) | 940607552) * 464) + 1280169091;
            int i6 = (i5 << 13) ^ i5;
            int i7 = i6 ^ (i6 >>> 17);
            ((int[]) objArr[0])[0] = i7 ^ (i7 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(false, new int[]{37, 16, 0, 4}, new byte[]{1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(true, new int[]{53, 16, 0, 1}, new byte[]{1, 0, 1, 1, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {583487883};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.getGidForName("") + 1), AndroidCharacter.getMirror('0') + 1140, Color.green(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1280169091, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf2 = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                    int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L) + 872;
                    int i8 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34;
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[15], bArr4[7], bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, packedPositionGroup2, i8, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ImageFormat.getBitsPerPixel(0) + 1), 1089 - TextUtils.lastIndexOf("", '0'), View.combineMeasuredStates(0, 0) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 872;
                    int i9 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[15], bArr5[7], bArr5[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMakeMeasureSpec, jumpTapTimeout, i9, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(false, new int[]{0, 22, 164, 1}, new byte[]{1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(false, new int[]{22, 15, 0, 11}, new byte[]{1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0, 0, 1, 1, 1}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char jumpTapTimeout2 = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                        int touchSlop2 = (ViewConfiguration.getTouchSlop() >> 8) + 872;
                        int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[29], bArr6[23], bArr6[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout2, touchSlop2, fadingEdgeLength, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
                        int i10 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
                        int i11 = 36 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1));
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[34], bArr7[15], bArr7[18], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i10, i11, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (((int[]) objArr[2])[0] == ((int[]) objArr[3])[0]) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i12 = ((int[]) objArr[0])[0];
            int i13 = ((int[]) objArr[2])[0];
            int i14 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i15 = ~System.identityHashCode(this);
            int i16 = i12 + 894226020 + (((~(i15 | 554097890)) | (-601808099)) * (-160)) + (((~(i15 | (-601492643))) | 554097890) * 160);
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr19[0])[0] = i18 ^ (i18 << 5);
            int i19 = WakelockPlusApiCompanion + 67;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i19 % 128;
            if (i19 % 2 == 0) {
                int i20 = 4 / 3;
            }
            super.onCreate(p0);
            FeedbackActivityBinding feedbackActivityBindingIsEnabledMessageCompanion = FeedbackActivityBinding.IsEnabledMessageCompanion(getLayoutInflater());
            this.ToggleMessageCompanion = feedbackActivityBindingIsEnabledMessageCompanion;
            if (feedbackActivityBindingIsEnabledMessageCompanion == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBindingIsEnabledMessageCompanion = null;
            }
            setContentView(feedbackActivityBindingIsEnabledMessageCompanion.ColorUtilsCompanion());
            IsEnabledMessageCompanion();
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                int i21 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
                WakelockPlusApiCompanion = i21 % 128;
                int i22 = i21 % 2;
                this.FlutterError = extras.getString("primary_button_text");
                this.IsEnabledMessage = extras.getString("secondary_button_text");
                this.IsEnabledMessageCompanion = extras.getString("title_text");
                int i23 = ((int[]) objArr19[0])[0];
                int i24 = i23 * i23;
                int i25 = -(477595771 * i23);
                int i26 = ((i24 | i25) << 1) - (i24 ^ i25);
                int i27 = -(i23 * 1806268537);
                int i28 = (i26 & i27) + (i27 | i26);
                int i29 = ((i28 | 532298276) << 1) - (532298276 ^ i28);
                int i30 = i29 >> 28;
                int i31 = (((i30 | (-31)) << 1) - (i30 ^ (-31))) / 16;
                int i32 = (i31 ^ 1) + ((i31 & 1) << 1);
                int i33 = (i29 & i32) + (i32 | i29);
                int i34 = i29 >> 17;
                int i35 = (-(i33 ^ ((((((-65535) | i34) << 1) - (i34 ^ (-65535))) / 32768) + 1))) + 7;
                int i36 = i35 >> 22;
                int i37 = ((i36 & (-2047)) + (i36 | (-2047))) / 1024;
                int i38 = ((i37 | 1) << 1) - (i37 ^ 1);
                this.ColorUtilsCompanion = extras.getString("27/21/description_text".substring(42378 / ((i35 & (-((i38 & 1) + (i38 | 1)))) * AnalyticsListener.EVENT_AUDIO_INPUT_FORMAT_CHANGED)));
                this.ColorUtils = extras.getString("title_screen_text");
                this.WakelockPlusApiCompanion = Integer.valueOf(extras.getInt("image_resource"));
                this.Messages_gKt = extras.getParcelableArrayList("info_list");
            }
            IsEnabledMessageCompanion(-1895591092, DefaultEbmlReader.AnonymousClass1.IsEnabledMessage(), DefaultEbmlReader.AnonymousClass1.IsEnabledMessage(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_error_no_fingerprints).substring(0, 1).length() - 1396373459, 1895591094);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 == null) {
            throw null;
        }
        int i39 = WakelockPlusApiCompanion + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i39 % 128;
        int i40 = i39 % 2;
        for (String str : strArr3) {
            arrayList.add(str);
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FeedbackActivityBinding feedbackActivityBinding = this.ToggleMessageCompanion;
        FeedbackActivityBinding feedbackActivityBinding2 = null;
        if (feedbackActivityBinding == null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            feedbackActivityBinding = null;
        }
        setSupportActionBar(feedbackActivityBinding.Messages_gKt);
        FeedbackActivityBinding feedbackActivityBinding3 = this.ToggleMessageCompanion;
        if (feedbackActivityBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            feedbackActivityBinding3 = null;
        }
        SomaToolbar somaToolbar = feedbackActivityBinding3.Messages_gKt;
        FeedbackActivity feedbackActivity = this;
        SomaToolbar.setBackEnabled$default(somaToolbar, feedbackActivity, true, null, 4, null);
        FeedbackActivityBinding feedbackActivityBinding4 = this.ToggleMessageCompanion;
        if (feedbackActivityBinding4 == null) {
            int i5 = WakelockPlusApiCompanion + 51;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            if (i5 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            feedbackActivityBinding2 = feedbackActivityBinding4;
        }
        feedbackActivityBinding2.Messages_gKt.setBackDrawable(feedbackActivity, ContextCompat.getDrawable(this, br.com.xpinc.stock.widget.R.drawable.IsEnabledMessageCompanion));
        ActivityExtensionsKt.IsEnabledMessageCompanion(BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), -1271219204, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), new Object[]{this}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1271219204);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FeedbackActivity feedbackActivity = (FeedbackActivity) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(feedbackActivity, "");
        feedbackActivity.setResult(-1, new Intent().putExtra("callback", FeedbackCallback.IsEnabledMessage));
        feedbackActivity.finish();
        int i2 = WakelockPlusApiCompanion + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private static final void IsEnabledMessage(FeedbackActivity feedbackActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(feedbackActivity, "");
        feedbackActivity.setResult(0, new Intent());
        feedbackActivity.finish();
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void IsEnabledMessageCompanion(FeedbackActivity feedbackActivity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(feedbackActivity, "");
        feedbackActivity.setResult(-1, new Intent().putExtra("callback", FeedbackCallback.FlutterError));
        feedbackActivity.finish();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 23;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final FeedbackActivity feedbackActivity = (FeedbackActivity) objArr[0];
        int i = 2 % 2;
        String str = feedbackActivity.IsEnabledMessageCompanion;
        Object obj = null;
        if (str != null) {
            FeedbackActivityBinding feedbackActivityBinding = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding = null;
            }
            SomaTextView somaTextView = feedbackActivityBinding.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            FeedbackActivityBinding feedbackActivityBinding2 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding2 = null;
            }
            feedbackActivityBinding2.ToggleMessage.setText(str);
        } else {
            FeedbackActivityBinding feedbackActivityBinding3 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding3 = null;
            }
            SomaTextView somaTextView2 = feedbackActivityBinding3.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.FlutterError(somaTextView2);
        }
        String str2 = feedbackActivity.FlutterError;
        if (str2 != null) {
            FeedbackActivityBinding feedbackActivityBinding4 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding4 = null;
            }
            SomaButton somaButton = feedbackActivityBinding4.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaButton}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            FeedbackActivityBinding feedbackActivityBinding5 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding5 = null;
            }
            feedbackActivityBinding5.ColorUtils.setText(str2);
            FeedbackActivityBinding feedbackActivityBinding6 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding6 == null) {
                int i2 = WakelockPlusApiCompanion + 111;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding6 = null;
            }
            feedbackActivityBinding6.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.feedback.FeedbackActivity$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessage + 89;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        FeedbackActivity.FlutterError(this.IsEnabledMessageCompanion, view);
                        int i6 = 16 / 0;
                    } else {
                        FeedbackActivity.FlutterError(this.IsEnabledMessageCompanion, view);
                    }
                    int i7 = ColorUtilsCompanion + 51;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
        } else {
            FeedbackActivityBinding feedbackActivityBinding7 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding7 = null;
            }
            SomaButton somaButton2 = feedbackActivityBinding7.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaButton2, "");
            ExtentionsKt.FlutterError(somaButton2);
        }
        FeedbackActivityBinding feedbackActivityBinding8 = feedbackActivity.ToggleMessageCompanion;
        if (feedbackActivityBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            feedbackActivityBinding8 = null;
        }
        feedbackActivityBinding8.Messages_gKt.setNavigationOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.feedback.FeedbackActivity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 35;
                IsEnabledMessage = i5 % 128;
                Object obj2 = null;
                if (i5 % 2 != 0) {
                    FeedbackActivity.IsEnabledMessageCompanion(this.FlutterError, view);
                    throw null;
                }
                FeedbackActivity.IsEnabledMessageCompanion(this.FlutterError, view);
                int i6 = ColorUtils + 115;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    return;
                }
                obj2.hashCode();
                throw null;
            }
        });
        String str3 = feedbackActivity.ColorUtils;
        if (str3 != null) {
            FeedbackActivityBinding feedbackActivityBinding9 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding9 = null;
            }
            feedbackActivityBinding9.Messages_gKt.setTitle(str3);
        } else {
            ActionBar supportActionBar = feedbackActivity.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.FlutterError(false);
            }
        }
        String str4 = feedbackActivity.IsEnabledMessage;
        if (str4 != null) {
            FeedbackActivityBinding feedbackActivityBinding10 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = WakelockPlusApiCompanion + 21;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
                int i5 = i4 % 2;
                feedbackActivityBinding10 = null;
            }
            ConstraintLayout constraintLayout = feedbackActivityBinding10.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{constraintLayout}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            FeedbackActivityBinding feedbackActivityBinding11 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding11 == null) {
                int i6 = WakelockPlusApiCompanion + 73;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
                int i7 = i6 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding11 = null;
            }
            feedbackActivityBinding11.WakelockPlusApiCompanion.setTitle(str4);
            FeedbackActivityBinding feedbackActivityBinding12 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding12 = null;
            }
            feedbackActivityBinding12.WakelockPlusApiCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.feedback.FeedbackActivity$$ExternalSyntheticLambda2
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i8 = 2 % 2;
                    int i9 = ColorUtils + 49;
                    IsEnabledMessage = i9 % 128;
                    int i10 = i9 % 2;
                    FeedbackActivity.ColorUtils(this.FlutterError, view);
                    int i11 = ColorUtils + 49;
                    IsEnabledMessage = i11 % 128;
                    int i12 = i11 % 2;
                }
            });
        } else {
            FeedbackActivityBinding feedbackActivityBinding13 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding13 == null) {
                int i8 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
                WakelockPlusApiCompanion = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding13 = null;
            }
            ConstraintLayout constraintLayout2 = feedbackActivityBinding13.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "");
            ExtentionsKt.FlutterError(constraintLayout2);
        }
        if (feedbackActivity.ColorUtilsCompanion != null) {
            FeedbackActivityBinding feedbackActivityBinding14 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding14 = null;
            }
            SomaTextView somaTextView3 = feedbackActivityBinding14.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            FeedbackActivityBinding feedbackActivityBinding15 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding15 == null) {
                int i10 = WakelockPlusApiCompanion + 57;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i10 % 128;
                if (i10 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    obj.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding15 = null;
            }
            feedbackActivityBinding15.IsEnabledMessage.setText(feedbackActivity.ColorUtilsCompanion);
        } else {
            FeedbackActivityBinding feedbackActivityBinding16 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding16 = null;
            }
            SomaTextView somaTextView4 = feedbackActivityBinding16.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(somaTextView4, "");
            ExtentionsKt.FlutterError(somaTextView4);
        }
        Integer num = feedbackActivity.WakelockPlusApiCompanion;
        if (num != null) {
            int i11 = WakelockPlusApiCompanion + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i11 % 128;
            int i12 = i11 % 2;
            int iIntValue = num.intValue();
            FeedbackActivityBinding feedbackActivityBinding17 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding17 = null;
            }
            AppCompatImageView appCompatImageView = feedbackActivityBinding17.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            FeedbackActivityBinding feedbackActivityBinding18 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding18 = null;
            }
            feedbackActivityBinding18.FlutterError.setImageResource(iIntValue);
        } else {
            FeedbackActivityBinding feedbackActivityBinding19 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding19 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding19 = null;
            }
            AppCompatImageView appCompatImageView2 = feedbackActivityBinding19.FlutterError;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            ExtentionsKt.FlutterError(appCompatImageView2);
        }
        List<FeedbackInfo> list = feedbackActivity.Messages_gKt;
        if (list == null) {
            FeedbackActivityBinding feedbackActivityBinding20 = feedbackActivity.ToggleMessageCompanion;
            if (feedbackActivityBinding20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                feedbackActivityBinding20 = null;
            }
            RecyclerView recyclerView = feedbackActivityBinding20.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "");
            ExtentionsKt.FlutterError(recyclerView);
            return null;
        }
        FeedbackActivityBinding feedbackActivityBinding21 = feedbackActivity.ToggleMessageCompanion;
        if (feedbackActivityBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            feedbackActivityBinding21 = null;
        }
        RecyclerView recyclerView2 = feedbackActivityBinding21.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{recyclerView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        FeedbackActivityBinding feedbackActivityBinding22 = feedbackActivity.ToggleMessageCompanion;
        if (feedbackActivityBinding22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            feedbackActivityBinding22 = null;
        }
        feedbackActivityBinding22.IsEnabledMessageCompanion.setAdapter(new FeedbackAdapter(list));
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FeedbackActivity feedbackActivity = (FeedbackActivity) objArr[0];
        Intent intent = (Intent) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.startActivity(intent);
            feedbackActivity.overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
            int i3 = 36 / 0;
            return null;
        }
        super.startActivity(intent);
        feedbackActivity.overridePendingTransition(br.com.xpinc.stock.shared.R.anim.ColorUtilsCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion);
        return null;
    }

    @Override // android.app.Activity
    public final void finish() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            super.finish();
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
        } else {
            super.finish();
            overridePendingTransition(br.com.xpinc.stock.shared.R.anim.IsEnabledMessageCompanion, br.com.xpinc.stock.shared.R.anim.IsEnabledMessage);
            throw null;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
            int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
            int iResolveSizeAndState = 35 - View.resolveSizeAndState(0, 0, 0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[34], bArr[15], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, scrollBarSize, iResolveSizeAndState, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(false, new int[]{0, 22, 164, 1}, new byte[]{1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(false, new int[]{22, 15, 0, 11}, new byte[]{1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0, 0, 1, 1, 1}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
            int i4 = 873 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
            int iNormalizeMetaState = 35 - KeyEvent.normalizeMetaState(0);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[29], bArr2[23], bArr2[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i4, iNormalizeMetaState, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c3 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                int i5 = 873 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 35;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[15], bArr3[7], bArr3[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c3, i5, maxKeyCode, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().navigation;
            int i9 = ~i8;
            int i10 = (((-536491316) + (((~((-358263017) | i9)) | (~((-797327517) | i8))) * 210)) + (((~(i8 | (-274245729))) | (~(i9 | (-713310229)))) * 210)) - 617845826;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(false, new int[]{37, 16, 0, 4}, new byte[]{1, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1, 1, 0}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(true, new int[]{53, 16, 0, 1}, new byte[]{1, 0, 1, 1, 0, 1, 1, 0, 1, 1, 1, 1, 1, 0, 1, 1}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1882396462};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.blue(0), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1188, 32 - ImageFormat.getBitsPerPixel(0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -617845826, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 872;
                    int iAlpha = 35 - Color.alpha(0);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[15], bArr4[7], bArr4[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, windowTouchSlop, iAlpha, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 1090 - (ViewConfiguration.getPressedStateDuration() >> 16), 52 - TextUtils.getTrimmedLength("")), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 873;
                    int size = 35 - View.MeasureSpec.getSize(0);
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[15], bArr5[7], bArr5[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), iLastIndexOf, size, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(false, new int[]{0, 22, 164, 1}, new byte[]{1, 0, 1, 0, 0, 1, 0, 1, 0, 1, 0, 1, 1, 0, 0, 1, 1, 0, 0, 1, 1, 0}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(false, new int[]{22, 15, 0, 11}, new byte[]{1, 0, 1, 0, 1, 0, 1, 0, 1, 0, 0, 0, 1, 1, 1}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char scrollBarSize2 = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                        int i13 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        int iArgb = Color.argb(0, 0, 0, 0) + 35;
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[29], bArr6[23], bArr6[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize2, i13, iArgb, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        int iResolveSizeAndState2 = View.resolveSizeAndState(0, 0, 0) + 872;
                        int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[34], bArr7[15], bArr7[18], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, iResolveSizeAndState2, packedPositionType, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                    c = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i14 = ((int[]) objArr[c])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 == i14) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i19 = i16 + (-724652304) + (((~(407155545 | iFreeMemory)) | 613942306) * (-140)) + ((~(1021097851 | iFreeMemory)) * 70) + (((~(iFreeMemory | 748434987)) | 886605170) * 70);
            int i20 = (i19 << 13) ^ i19;
            int i21 = i20 ^ (i20 >>> 17);
            ((int[]) objArr19[0])[0] = i21 ^ (i21 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                int i22 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 85;
                WakelockPlusApiCompanion = i22 % 128;
                int i23 = i22 % 2;
                arrayList.add(str);
            }
        }
        Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
        Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i24 = ((int[]) objArr[0])[0];
        int i25 = ((int[]) objArr[2])[0];
        int i26 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i27 = ~((-1129659923) | iIdentityHashCode);
        int i28 = ~iIdentityHashCode;
        int i29 = i24 + (-1701874876) + ((i27 | (~(1138737010 | i28))) * (-406)) + ((~((-1112806401) | i28)) * (-406)) + (((~(iIdentityHashCode | (-25930611))) | (~(1129659922 | i28))) * WalletConstants.ERROR_CODE_SPENDING_LIMIT_EXCEEDED);
        int i30 = (i29 << 13) ^ i29;
        int i31 = i30 ^ (i30 >>> 17);
        ((int[]) objArr20[0])[0] = i31 ^ (i31 << 5);
    }

    static void ColorUtils() {
        WakelockPlusApi = new char[]{7898, 8023, 8022, 8016, 8018, 8009, 8013, 8023, 7856, 7855, 8008, 7849, 7865, 8023, 8007, 8010, 8013, 8016, 7841, 7846, 8012, 8016, 7780, 7729, 7737, 7686, 7686, 7742, 7739, 7725, 7731, 7734, 7732, 7736, 7733, 7739, 7733, 7780, 7726, 7729, 7732, 7734, 7736, 7734, 7734, 7706, 7696, 7739, 7738, 7735, 7703, 7709, 7739, 7785, 7738, 7737, 7732, 7684, 7688, 7728, 7735, 7689, 7741, 7723, 7731, 7731, 7724, 7732, 7737};
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = WakelockPlusApiCompanion + 97;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onStart();
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 7;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent p0) {
        IsEnabledMessageCompanion(815347685, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this, p0}, DefaultEbmlReader.AnonymousClass1.IsEnabledMessage(), -815347685);
    }

    private void IsEnabledMessage() {
        IsEnabledMessageCompanion(-1895591092, DefaultEbmlReader.AnonymousClass1.IsEnabledMessage(), DefaultEbmlReader.AnonymousClass1.IsEnabledMessage(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{this}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_error_no_fingerprints).substring(0, 1).length() - 1396373459, 1895591094);
    }

    private static final void FlutterError(FeedbackActivity feedbackActivity) {
        IsEnabledMessageCompanion(-350987532, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{feedbackActivity}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), 350987533);
    }

    private static /* synthetic */ void WakelockPlusApi(FeedbackActivity feedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(feedbackActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(FeedbackActivity feedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(feedbackActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(FeedbackActivity feedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 107;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                IsEnabledMessageCompanion(-350987532, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{feedbackActivity}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), 350987533);
                Callback.onClick_exit();
                int i4 = 60 / 0;
            } else {
                IsEnabledMessageCompanion(-350987532, UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), UserContentController.AnonymousClass2.ColorUtilsCompanion(), new Object[]{feedbackActivity}, UserContentController.AnonymousClass2.ColorUtilsCompanion(), 350987533);
                Callback.onClick_exit();
            }
            int i5 = WakelockPlusApiCompanion + 87;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            if (i5 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        ColorUtils();
        INSTANCE = new Companion(null);
        int i = WakelockPlusApiCodec + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 != 0) {
            int i2 = 7 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(FeedbackActivity feedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(feedbackActivity, view);
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void FlutterError(FeedbackActivity feedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 107;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(feedbackActivity, view);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(FeedbackActivity feedbackActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(feedbackActivity, view);
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 113;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
    }
}
