package br.com.xpinc.pdfviewer.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.media.AudioTrack;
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
import androidx.core.content.FileProvider;
import br.com.rico.mobile.R;
import br.com.xpinc.acquisition.checkout.fixedincome.term.presentation.FixedIncomeTermFragment$$ExternalSyntheticLambda4;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityPdfviewerV2Binding;
import br.com.xpinc.mobile.commons.pdfviewer.databinding.LayoutIncomePermissionErrorBinding;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pdfviewer.presentation.model.AdditionalResourcesVO;
import br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation;
import br.com.xpinc.pdfviewer.presentation.model.OperationResult;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.github.barteksc.pdfviewer.listener.OnErrorListener;
import com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener;
import com.google.common.base.Ascii;
import com.qualtrics.digital.ViewCounter;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaProgressBar;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\f\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\f\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\f\u0010\u001cJ\u000f\u0010\f\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\f\u0010\u001eJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\f\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0018\u0010\u0003R\u001b\u0010$\u001a\u00020\"8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010\u001a\u001a\u00020&8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001a\u0010'R\"\u0010)\u001a\u00020(8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010/R\u0016\u0010\f\u001a\u00020\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010/R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010/R\u0016\u0010 \u001a\u0002008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u00101R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u00102"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/PdfViewerV2Activity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "WakelockPlusApiCompanion", "Messages_gKt", "Ljava/io/File;", "ColorUtilsCompanion", "(Ljava/io/File;)V", "", "(Ljava/lang/Throwable;)V", "WakelockPlusApiCompanionExternalSyntheticLambda0", "", "p1", "(Ljava/lang/String;Ljava/lang/String;)V", "ColorUtils", "ToggleMessage", "ToggleMessageCompanion", "Lbr/com/xpinc/pdfviewer/presentation/model/AdditionalResourcesVO;", "FlutterError", "(Lbr/com/xpinc/pdfviewer/presentation/model/AdditionalResourcesVO;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;", "(Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;)V", "", "()I", "(Ljava/io/File;Ljava/lang/String;)V", "WakelockPlusApi", "WakelockPlusApiCodec", "Lbr/com/xpinc/pdfviewer/presentation/PdfViewerViewModel;", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xpinc/pdfviewer/presentation/PdfViewerViewModel;", "Lbr/com/xpinc/mobile/commons/pdfviewer/databinding/ActivityPdfviewerV2Binding;", "Lbr/com/xpinc/mobile/commons/pdfviewer/databinding/ActivityPdfviewerV2Binding;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Ljava/lang/String;", "", "Z", "Ljava/io/File;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerV2Activity extends BaseMvvmActivity {
    private static byte[] ArtificialStackFrames;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] FlutterError;
    private static int Messages_gKt;
    private static int ToggleMessage;
    private static short[] WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int WakelockPlusApiCompanioncodec2;
    private static int _BOUNDARY;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private File Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private boolean WakelockPlusApi;
    private ActivityPdfviewerV2Binding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final ViewModelDelegate IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private String FlutterError;

    @Inject
    public IReporter reporter;
    private static final byte[] $$c = {49, 126, -32, 82};
    private static final int $$d = 200;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {32, 44, -39, Ascii.ESC, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 178;
    private static int CoroutineDebuggingKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCodec = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String ColorUtils = "";

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private String ColorUtilsCompanion = "";

    private static String $$e(int i, byte b, short s) {
        int i2 = i * 3;
        byte[] bArr = $$c;
        int i3 = 3 - (s * 4);
        int i4 = b + 114;
        byte[] bArr2 = new byte[1 - i2];
        int i5 = 0 - i2;
        int i6 = -1;
        if (bArr == null) {
            i4 += i3;
            i6 = -1;
        }
        while (true) {
            int i7 = i3;
            int i8 = i4;
            int i9 = i6 + 1;
            bArr2[i9] = (byte) i8;
            int i10 = i7 + 1;
            if (i9 == i5) {
                return new String(bArr2, 0);
            }
            i3 = i10;
            i4 = bArr[i10] + i8;
            i6 = i9;
        }
    }

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i6);
        int i9 = ~i4;
        int i10 = ~i6;
        int i11 = i8 | (~(i9 | i10 | i5));
        int i12 = (~(i6 | i9 | i5)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i4 + i5 + i3 + (563899752 * i2) + (667302295 * i);
        int i15 = i14 * i14;
        int i16 = ((i4 * 1426164010) - 416808960) + (1426164010 * i5) + (i11 * 480671447) + (i12 * 480671447) + (480671447 * i13) + (1906835456 * i3) + ((-1270874112) * i2) + (1914175488 * i) + ((-1995833344) * i15);
        int i17 = (i4 * (-901935710)) + 144807674 + (i5 * (-901935710)) + (i11 * 171) + (i12 * 171) + (i13 * 171) + (i3 * (-901935539)) + (i2 * 42244168) + (i * (-913566613)) + (i15 * (-1006501888));
        switch (i16 + (i17 * i17 * (-1006239744))) {
            case 1:
                return IsEnabledMessage(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtilsCompanion(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return Messages_gKt(objArr);
            case 6:
                return ToggleMessageCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            default:
                return ColorUtils(objArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r7, byte r8, short r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r0 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.$$a
            int r8 = r8 * 3
            int r8 = 37 - r8
            int r9 = 25 - r9
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L29
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L24:
            r3 = r0[r8]
            r6 = r3
            r3 = r7
            r7 = r6
        L29:
            int r8 = r8 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.a(short, byte, short, java.lang.Object[]):void");
    }

    public PdfViewerV2Activity() {
        final PdfViewerV2Activity pdfViewerV2Activity = this;
        this.IsEnabledMessage = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(PdfViewerViewModel.class), pdfViewerV2Activity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtils + 67;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = pdfViewerV2Activity.getVmFactory();
                int i4 = ColorUtils + 45;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 28 / 0;
                }
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 105;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtils = ColorUtils();
                int i4 = ColorUtils + 25;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return daggerViewModelFactoryColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    /* JADX INFO: renamed from: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/PdfViewerV2Activity$Companion;", "", "<init>", "()V", "BUNDLE_PDF_URL", "", "BUNDLE_PAGE_TITLE", "BUNDLE_DARK_THEME", "typePdf", "showProgressBar", "", "showPdfLayout", "showErrorLayout", "lastStep", "newIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "url", "title", "isDarkTheme", "", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Landroid/content/Intent;", "pdfviewer_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static /* synthetic */ Intent ColorUtilsCompanion(Context context, String str, String str2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intent intentIsEnabledMessageCompanion = IsEnabledMessageCompanion(context, str, str2, Boolean.TRUE);
                int i3 = IsEnabledMessageCompanion + 89;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return intentIsEnabledMessageCompanion;
                }
                obj.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion(context, str, str2, Boolean.TRUE);
            throw null;
        }

        private static Intent IsEnabledMessageCompanion(Context context, String str, String str2, Boolean bool) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            Intent intentPutExtra = new Intent(context, (Class<?>) PdfViewerV2Activity.class).putExtra("pdf_url", str).putExtra("page_title", str2).putExtra("dark_theme", bool);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "");
            int i2 = IsEnabledMessageCompanion + 83;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return intentPutExtra;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        _BOUNDARY = 1;
        IsEnabledMessageCompanion();
        FlutterError = new KProperty[]{Reflection.property1(new PropertyReference1Impl(PdfViewerV2Activity.class, "viewModel", "getViewModel()Lbr/com/xpinc/pdfviewer/presentation/PdfViewerViewModel;", 0))};
        Object obj = null;
        INSTANCE = new Companion(null);
        int i = CoroutineDebuggingKt + 23;
        _BOUNDARY = i % 128;
        if (i % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final PdfViewerViewModel IsEnabledMessage() {
        ViewModelDelegate viewModelDelegate;
        PdfViewerV2Activity pdfViewerV2Activity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 59;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            viewModelDelegate = this.IsEnabledMessage;
            pdfViewerV2Activity = this;
            kProperty = FlutterError[0];
        } else {
            viewModelDelegate = this.IsEnabledMessage;
            pdfViewerV2Activity = this;
            kProperty = FlutterError[0];
        }
        return (PdfViewerViewModel) viewModelDelegate.FlutterError(pdfViewerV2Activity, kProperty);
    }

    public final IReporter getReporter() {
        int i = 2 % 2;
        IReporter iReporter = this.reporter;
        Object obj = null;
        if (iReporter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
        int i3 = i2 + 53;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 55;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return iReporter;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r11) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCodec
            int r1 = r1 + 113
            int r2 = r1 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L2c
            r10.ColorUtils()
            int r1 = r10.ColorUtilsCompanion()
            r10.setTheme(r1)
            super.onCreate(r11)
            android.view.LayoutInflater r11 = r10.getLayoutInflater()
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityPdfviewerV2Binding r11 = br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityPdfviewerV2Binding.FlutterError(r11)
            r10.IsEnabledMessageCompanion = r11
            r1 = 75
            int r1 = r1 / r2
            if (r11 != 0) goto L54
            goto L45
        L2c:
            r10.ColorUtils()
            int r1 = r10.ColorUtilsCompanion()
            r10.setTheme(r1)
            super.onCreate(r11)
            android.view.LayoutInflater r11 = r10.getLayoutInflater()
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityPdfviewerV2Binding r11 = br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityPdfviewerV2Binding.FlutterError(r11)
            r10.IsEnabledMessageCompanion = r11
            if (r11 != 0) goto L54
        L45:
            java.lang.String r11 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r11)
            int r11 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r11 = r11 + 75
            int r1 = r11 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCodec = r1
            int r11 = r11 % r0
            r11 = 0
        L54:
            androidx.constraintlayout.widget.ConstraintLayout r11 = r11.ColorUtils()
            android.view.View r11 = (android.view.View) r11
            r10.setContentView(r11)
            r10.ToggleMessage()
            r10.WakelockPlusApiCompanion()
            r10.ToggleMessageCompanion()
            r10.Messages_gKt()
            br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel r11 = r10.IsEnabledMessage()
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r2] = r11
            int r3 = com.google.android.gms.internal.measurement.zzee.ColorUtils()
            int r4 = com.google.android.gms.internal.measurement.zzee.ColorUtils()
            int r6 = com.google.android.gms.internal.measurement.zzee.ColorUtils()
            int r5 = com.google.android.gms.internal.measurement.zzee.ColorUtils()
            r7 = 1285872144(0x4ca4da10, float:8.642982E7)
            r9 = -1285872144(0xffffffffb35b25f0, float:-5.1024415E-8)
            br.com.xpinc.pdfviewer.presentation.PdfViewerViewModel.ColorUtilsCompanion(r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r0 = r10.FlutterError
            r11.FlutterError(r0)
            java.lang.String r11 = r10.getPackageName()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r11)
            java.lang.String r11 = ".provider"
            r0.append(r11)
            java.lang.String r11 = r0.toString()
            r10.ColorUtils = r11
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.onCreate(android.os.Bundle):void");
    }

    private static final void FlutterError(PdfViewerV2Activity pdfViewerV2Activity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pdfViewerV2Activity, "");
            File file = pdfViewerV2Activity.Messages_gKt;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(pdfViewerV2Activity, "");
        File file2 = pdfViewerV2Activity.Messages_gKt;
        if (file2 != null) {
            pdfViewerV2Activity.ColorUtilsCompanion(file2, pdfViewerV2Activity.ColorUtilsCompanion);
            int i3 = WakelockPlusApiCodec + 75;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 5 % 4;
            }
        }
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding = this.IsEnabledMessageCompanion;
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding2 = null;
        if (activityPdfviewerV2Binding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPdfviewerV2Binding = null;
        }
        activityPdfviewerV2Binding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$$ExternalSyntheticLambda6
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 91;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    PdfViewerV2Activity.ColorUtils(this.ColorUtilsCompanion, view);
                    int i4 = 1 / 0;
                } else {
                    PdfViewerV2Activity.ColorUtils(this.ColorUtilsCompanion, view);
                }
                int i5 = IsEnabledMessage + 71;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding3 = this.IsEnabledMessageCompanion;
        if (activityPdfviewerV2Binding3 == null) {
            int i2 = WakelockPlusApiCodec + 71;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                throw null;
            }
            int i4 = WakelockPlusApiCodec + 71;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
        } else {
            activityPdfviewerV2Binding2 = activityPdfviewerV2Binding3;
        }
        activityPdfviewerV2Binding2.ColorUtils.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 81;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    Object[] objArr = {this.IsEnabledMessageCompanion, view};
                    int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
                    PdfViewerV2Activity.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), objArr, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -1580209823, 1580209825, iIsEnabledMessageCompanion);
                    return;
                }
                Object[] objArr2 = {this.IsEnabledMessageCompanion, view};
                int iIsEnabledMessageCompanion2 = ViewCounter.IsEnabledMessageCompanion();
                PdfViewerV2Activity.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), objArr2, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -1580209823, 1580209825, iIsEnabledMessageCompanion2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void ColorUtilsCompanion(PdfViewerV2Activity pdfViewerV2Activity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pdfViewerV2Activity, "");
            pdfViewerV2Activity.IsEnabledMessage().FlutterError(pdfViewerV2Activity.FlutterError);
        } else {
            Intrinsics.checkNotNullParameter(pdfViewerV2Activity, "");
            pdfViewerV2Activity.IsEnabledMessage().FlutterError(pdfViewerV2Activity.FlutterError);
            throw null;
        }
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        IsEnabledMessage().IsEnabledMessageCompanion().observe(this, new PdfViewerV2Activity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                ColorUtils = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    PdfViewerV2Activity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (OperationResult) obj);
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = PdfViewerV2Activity.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (OperationResult) obj);
                int i4 = FlutterError + 67;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 43;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(PdfViewerV2Activity pdfViewerV2Activity, OperationResult operationResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerV2Activity, "");
        Object obj = null;
        if (operationResult instanceof OperationResult.Success) {
            int i2 = WakelockPlusApiCodec + 25;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            if (i2 % 2 != 0) {
                File file = ((OperationResult.Success) operationResult).getFile();
                pdfViewerV2Activity.Messages_gKt = file;
                pdfViewerV2Activity.ColorUtilsCompanion(file);
                obj.hashCode();
                throw null;
            }
            File file2 = ((OperationResult.Success) operationResult).getFile();
            pdfViewerV2Activity.Messages_gKt = file2;
            pdfViewerV2Activity.ColorUtilsCompanion(file2);
        } else if (operationResult instanceof OperationResult.Loading) {
            pdfViewerV2Activity.WakelockPlusApiCodec();
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
            WakelockPlusApiCodec = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (!(operationResult instanceof OperationResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 29;
            WakelockPlusApiCodec = i5 % 128;
            int i6 = i5 % 2;
            Object[] objArr = {pdfViewerV2Activity, ((OperationResult.Error) operationResult).getThrowable()};
            int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_screening_text).substring(9, 10).length() + 2066730813;
            ColorUtils(FixedIncomeTermFragment$$ExternalSyntheticLambda4.ColorUtils(), objArr, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -312050888, 312050891, length);
        }
        return Unit.INSTANCE;
    }

    private static final void ColorUtils(PdfViewerV2Activity pdfViewerV2Activity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerV2Activity, "");
        pdfViewerV2Activity.WakelockPlusApi();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
    }

    private static final void ColorUtilsCompanion(PdfViewerV2Activity pdfViewerV2Activity, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerV2Activity, "");
        pdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda0();
        IReporter reporter = pdfViewerV2Activity.getReporter();
        Intrinsics.checkNotNull(th);
        reporter.FlutterError(th);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(File p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 63;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(FixedIncomeTermFragment$$ExternalSyntheticLambda4.ColorUtils(), new Object[]{this}, ViewCounter.IsEnabledMessageCompanion(), FixedIncomeTermFragment$$ExternalSyntheticLambda4.ColorUtils(), 787441014, -787441009, FixedIncomeTermFragment$$ExternalSyntheticLambda4.ColorUtils());
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding = this.IsEnabledMessageCompanion;
        Object obj = null;
        if (activityPdfviewerV2Binding == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
            WakelockPlusApiCodec = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = 29 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityPdfviewerV2Binding = null;
        }
        activityPdfviewerV2Binding.IsEnabledMessageCompanion.fromFile(p0).defaultPage(0).enableSwipe(true).onLoad(new OnLoadCompleteListener() { // from class: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // com.github.barteksc.pdfviewer.listener.OnLoadCompleteListener
            public final void IsEnabledMessage(int i6) {
                int i7 = 2 % 2;
                int i8 = ColorUtils + 39;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                PdfViewerV2Activity.IsEnabledMessage(this.IsEnabledMessageCompanion);
                int i10 = ColorUtils + 37;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
            }
        }).onError(new OnErrorListener() { // from class: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // com.github.barteksc.pdfviewer.listener.OnErrorListener
            public final void ColorUtilsCompanion(Throwable th) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 81;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Object[] objArr = {this.IsEnabledMessage, th};
                int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
                PdfViewerV2Activity.ColorUtils(ViewCounter.IsEnabledMessageCompanion(), objArr, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 287845591, -287845584, iIsEnabledMessageCompanion);
                int i9 = ColorUtils + 33;
                FlutterError = i9 % 128;
                if (i9 % 2 != 0) {
                    return;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).load();
        int i6 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0020, code lost:
    
        if ((r7 instanceof br.com.xpinc.mobile.commons.documentfile.data.model.exception.InaccessibleRootException) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0026, code lost:
    
        if ((!(r7 instanceof br.com.xpinc.mobile.commons.documentfile.data.model.exception.InaccessibleRootException)) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002a, code lost:
    
        if ((r7 instanceof br.com.xpinc.mobile.commons.documentfile.data.model.exception.RemovedDirectoryException) == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x002c, code lost:
    
        r7 = r1.getString(br.com.xpinc.mobile.commons.pdfviewer.R.string.ColorUtils);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, "");
        r0 = r1.getString(br.com.xpinc.mobile.commons.pdfviewer.R.string.FlutterError);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        r1.ColorUtilsCompanion(r7, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0041, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0042, code lost:
    
        r1.WakelockPlusApiCompanionExternalSyntheticLambda0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0045, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0046, code lost:
    
        r7 = r1.getString(br.com.xpinc.mobile.commons.pdfviewer.R.string.ColorUtils);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, "");
        r0 = r1.getString(br.com.xpinc.mobile.commons.pdfviewer.R.string.ColorUtilsCompanion);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, "");
        r1.ColorUtilsCompanion(r7, r0);
        r7 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCodec + 31;
        br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r7) {
        /*
            r0 = 0
            r1 = r7[r0]
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity r1 = (br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity) r1
            r2 = 1
            r7 = r7[r2]
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            r3 = 2
            int r4 = r3 % r3
            int r4 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r4 = r4 + 125
            int r5 = r4 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCodec = r5
            int r4 = r4 % r3
            r5 = 0
            java.lang.String r6 = ""
            if (r4 != 0) goto L23
            boolean r2 = r7 instanceof br.com.xpinc.mobile.commons.documentfile.data.model.exception.InaccessibleRootException
            r4 = 52
            int r4 = r4 / r0
            if (r2 == 0) goto L28
            goto L46
        L23:
            boolean r0 = r7 instanceof br.com.xpinc.mobile.commons.documentfile.data.model.exception.InaccessibleRootException
            r0 = r0 ^ r2
            if (r0 == 0) goto L46
        L28:
            boolean r7 = r7 instanceof br.com.xpinc.mobile.commons.documentfile.data.model.exception.RemovedDirectoryException
            if (r7 == 0) goto L42
            int r7 = br.com.xpinc.mobile.commons.pdfviewer.R.string.ColorUtils
            java.lang.String r7 = r1.getString(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6)
            int r0 = br.com.xpinc.mobile.commons.pdfviewer.R.string.FlutterError
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r1.ColorUtilsCompanion(r7, r0)
            return r5
        L42:
            r1.WakelockPlusApiCompanionExternalSyntheticLambda0()
            return r5
        L46:
            int r7 = br.com.xpinc.mobile.commons.pdfviewer.R.string.ColorUtils
            java.lang.String r7 = r1.getString(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r6)
            int r0 = br.com.xpinc.mobile.commons.pdfviewer.R.string.ColorUtilsCompanion
            java.lang.String r0 = r1.getString(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r1.ColorUtilsCompanion(r7, r0)
            int r7 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCodec
            int r7 = r7 + 31
            int r0 = r7 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r0
            int r7 = r7 % r3
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            String string = getString(br.com.xpinc.mobile.commons.pdfviewer.R.string.ColorUtils);
            Intrinsics.checkNotNullExpressionValue(string, "");
            String string2 = getString(br.com.xpinc.mobile.commons.pdfviewer.R.string.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            ColorUtilsCompanion(string, string2);
            return;
        }
        String string3 = getString(br.com.xpinc.mobile.commons.pdfviewer.R.string.ColorUtils);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = getString(br.com.xpinc.mobile.commons.pdfviewer.R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        ColorUtilsCompanion(string3, string4);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding = this.IsEnabledMessageCompanion;
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding2 = null;
        if (activityPdfviewerV2Binding == null) {
            int i5 = i3 + 53;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 73 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            activityPdfviewerV2Binding = null;
        }
        LayoutIncomePermissionErrorBinding layoutIncomePermissionErrorBinding = activityPdfviewerV2Binding.ColorUtils;
        layoutIncomePermissionErrorBinding.ColorUtils.setText(p0);
        layoutIncomePermissionErrorBinding.IsEnabledMessage.setText(p1);
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding3 = this.IsEnabledMessageCompanion;
        if (activityPdfviewerV2Binding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            activityPdfviewerV2Binding2 = activityPdfviewerV2Binding3;
        }
        activityPdfviewerV2Binding2.WakelockPlusApi.setDisplayedChild(2);
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            getIntent().getExtras();
            throw null;
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.WakelockPlusApi = extras.getBoolean("dark_theme", false);
            this.ColorUtilsCompanion = extras.getString("page_title", "");
            this.FlutterError = extras.getString("pdf_url", "");
        }
        int i3 = WakelockPlusApiCodec + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 79 / 0;
        }
    }

    private static final void IsEnabledMessageCompanion(PdfViewerV2Activity pdfViewerV2Activity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 119;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerV2Activity, "");
        pdfViewerV2Activity.onBackPressed();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 47;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ToggleMessage() {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCodec
            int r1 = r1 + 49
            int r2 = r1 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L1a
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityPdfviewerV2Binding r1 = r11.IsEnabledMessageCompanion
            r4 = 83
            int r4 = r4 / 0
            if (r1 != 0) goto L22
            goto L1e
        L1a:
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityPdfviewerV2Binding r1 = r11.IsEnabledMessageCompanion
            if (r1 != 0) goto L22
        L1e:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L22:
            com.xpinc.soma.toolbar.SomaToolbar r1 = r1.ToggleMessage
            r4 = r1
            androidx.appcompat.widget.Toolbar r4 = (androidx.appcompat.widget.Toolbar) r4
            r11.setSupportActionBar(r4)
            r10 = r11
            androidx.appcompat.app.AppCompatActivity r10 = (androidx.appcompat.app.AppCompatActivity) r10
            r6 = 1
            r7 = 0
            r8 = 4
            r9 = 0
            r4 = r1
            r5 = r10
            com.xpinc.soma.toolbar.SomaToolbar.setBackEnabled$default(r4, r5, r6, r7, r8, r9)
            r4 = r11
            android.content.Context r4 = (android.content.Context) r4
            int r5 = br.com.xpinc.mobile.commons.pdfviewer.R.drawable.IsEnabledMessage
            android.graphics.drawable.Drawable r4 = androidx.core.content.ContextCompat.getDrawable(r4, r5)
            r1.setBackDrawable(r10, r4)
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$$ExternalSyntheticLambda2 r4 = new br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$$ExternalSyntheticLambda2
            r4.<init>()
            r1.setNavigationOnClickListener(r4)
            r1 = r3
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r11.setTitle(r1)
            br.com.xpinc.mobile.commons.pdfviewer.databinding.ActivityPdfviewerV2Binding r1 = r11.IsEnabledMessageCompanion
            if (r1 != 0) goto L6d
            int r1 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 21
            int r4 = r1 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCodec = r4
            int r1 = r1 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            if (r1 == 0) goto L6c
            int r1 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 19
            int r3 = r1 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCodec = r3
            int r1 = r1 % r0
            goto L6e
        L6c:
            throw r2
        L6d:
            r2 = r1
        L6e:
            com.xpinc.soma.typography.SomaTextView r0 = r2.WakelockPlusApiCompanion
            java.lang.String r1 = r11.ColorUtilsCompanion
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r0.setText(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.ToggleMessage():void");
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        IsEnabledMessage().ColorUtils().observe(this, new PdfViewerV2Activity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = PdfViewerV2Activity.FlutterError(this.IsEnabledMessageCompanion, (AdditionalResourcesVO) obj);
                int i5 = IsEnabledMessage + 45;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PdfViewerV2Activity pdfViewerV2Activity = (PdfViewerV2Activity) objArr[0];
        AdditionalResourcesVO additionalResourcesVO = (AdditionalResourcesVO) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(pdfViewerV2Activity, "");
        Intrinsics.checkNotNull(additionalResourcesVO);
        pdfViewerV2Activity.FlutterError(additionalResourcesVO);
        pdfViewerV2Activity.IsEnabledMessageCompanion(additionalResourcesVO);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return unit;
    }

    private final void FlutterError(final AdditionalResourcesVO p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 125;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        String buttonText = p0.getButtonText();
        if (buttonText != null) {
            int i4 = WakelockPlusApiCodec + 83;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            ActivityPdfviewerV2Binding activityPdfviewerV2Binding = this.IsEnabledMessageCompanion;
            if (activityPdfviewerV2Binding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                activityPdfviewerV2Binding = null;
            }
            SomaButton somaButton = activityPdfviewerV2Binding.IsEnabledMessage;
            Intrinsics.checkNotNull(somaButton);
            somaButton.setVisibility(0);
            somaButton.setText(buttonText);
            somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = 2 % 2;
                    int i7 = IsEnabledMessageCompanion + 107;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 == 0) {
                        PdfViewerV2Activity.FlutterError(p0, this, view);
                        throw null;
                    }
                    PdfViewerV2Activity.FlutterError(p0, this, view);
                    int i8 = IsEnabledMessageCompanion + 95;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                }
            });
        }
    }

    private static final void FlutterError(AdditionalResourcesVO additionalResourcesVO, PdfViewerV2Activity pdfViewerV2Activity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(additionalResourcesVO, "");
        Intrinsics.checkNotNullParameter(pdfViewerV2Activity, "");
        ButtonNavigation buttonNavigation = additionalResourcesVO.getButtonNavigation();
        if (buttonNavigation != null) {
            int i2 = WakelockPlusApiCodec + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            if (i2 % 2 == 0) {
                pdfViewerV2Activity.ColorUtilsCompanion(buttonNavigation);
                return;
            } else {
                pdfViewerV2Activity.ColorUtilsCompanion(buttonNavigation);
                throw null;
            }
        }
        pdfViewerV2Activity.finish();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 35 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda1
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCodec = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L1b
            br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation$CloseAffinity r1 = br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation.CloseAffinity.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            r2 = 92
            int r2 = r2 / 0
            if (r1 != 0) goto L79
            goto L23
        L1b:
            br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation$CloseAffinity r1 = br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation.CloseAffinity.INSTANCE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r1)
            if (r1 != 0) goto L79
        L23:
            boolean r1 = r4 instanceof br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation.CloseWithBundle
            if (r1 == 0) goto L51
            int r1 = br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCodec
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.WakelockPlusApiCompanionExternalSyntheticLambda1 = r2
            int r1 = r1 % r0
            br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation$CloseWithBundle r4 = (br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation.CloseWithBundle) r4
            java.lang.Integer r0 = r4.getRequestCode()
            if (r0 == 0) goto L46
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            android.content.Intent r4 = r4.getIntent()
            r3.startActivityForResult(r4, r0)
            goto L4d
        L46:
            android.content.Intent r4 = r4.getIntent()
            r3.startActivity(r4)
        L4d:
            r3.finish()
            return
        L51:
            boolean r0 = r4 instanceof br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation.CloseAffinityWithBundle
            if (r0 == 0) goto L73
            br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation$CloseAffinityWithBundle r4 = (br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation.CloseAffinityWithBundle) r4
            java.lang.Integer r0 = r4.getRequestCode()
            if (r0 == 0) goto L6b
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            android.content.Intent r4 = r4.getIntent()
            r3.startActivityForResult(r4, r0)
            goto L79
        L6b:
            android.content.Intent r4 = r4.getIntent()
            r3.startActivity(r4)
            goto L79
        L73:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L79:
            r3.finishAffinity()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.ColorUtilsCompanion(br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation):void");
    }

    private final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        if (!this.WakelockPlusApi) {
            return br.com.xpinc.mobile.commons.pdfviewer.R.style.IsEnabledMessage;
        }
        int i4 = br.com.xpinc.mobile.commons.pdfviewer.R.style.FlutterError;
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 31;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x030e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(short r25, int r26, byte r27, int r28, int r29, java.lang.Object[] r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 851
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity.b(short, int, byte, int, int, java.lang.Object[]):void");
    }

    private final void ColorUtilsCompanion(File p0, String p1) {
        int i = 2 % 2;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("application/pdf");
        intent.putExtra("android.intent.extra.STREAM", FileProvider.getUriForFile(this, this.ColorUtils, p0));
        intent.addFlags(1);
        startActivity(Intent.createChooser(intent, p1));
        int i2 = WakelockPlusApiCodec + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding = this.IsEnabledMessageCompanion;
        if (activityPdfviewerV2Binding == null) {
            int i5 = i3 + 119;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
            activityPdfviewerV2Binding = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                throw null;
            }
        }
        activityPdfviewerV2Binding.FlutterError.setVisibility(0);
    }

    private final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding = this.IsEnabledMessageCompanion;
        if (activityPdfviewerV2Binding == null) {
            int i2 = WakelockPlusApiCodec + 93;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            activityPdfviewerV2Binding = null;
        }
        activityPdfviewerV2Binding.WakelockPlusApi.setDisplayedChild(0);
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        PdfViewerV2Activity pdfViewerV2Activity = (PdfViewerV2Activity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 55;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            ActivityPdfviewerV2Binding activityPdfviewerV2Binding = pdfViewerV2Activity.IsEnabledMessageCompanion;
            obj.hashCode();
            throw null;
        }
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding2 = pdfViewerV2Activity.IsEnabledMessageCompanion;
        if (activityPdfviewerV2Binding2 == null) {
            int i4 = i3 + 65;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityPdfviewerV2Binding2 = null;
        }
        activityPdfviewerV2Binding2.WakelockPlusApi.setDisplayedChild(1);
        return null;
    }

    private final void IsEnabledMessageCompanion(AdditionalResourcesVO p0) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 71;
        WakelockPlusApiCodec = i3 % 128;
        ActivityPdfviewerV2Binding activityPdfviewerV2Binding = null;
        if (i3 % 2 == 0) {
            p0.getHasTopProgressBar();
            activityPdfviewerV2Binding.hashCode();
            throw null;
        }
        Boolean hasTopProgressBar = p0.getHasTopProgressBar();
        if (hasTopProgressBar != null) {
            int i4 = WakelockPlusApiCodec + 31;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 != 0) {
                hasTopProgressBar.booleanValue();
                activityPdfviewerV2Binding.hashCode();
                throw null;
            }
            boolean zBooleanValue = hasTopProgressBar.booleanValue();
            ActivityPdfviewerV2Binding activityPdfviewerV2Binding2 = this.IsEnabledMessageCompanion;
            if (activityPdfviewerV2Binding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 91;
                WakelockPlusApiCodec = i5 % 128;
                int i6 = i5 % 2;
            } else {
                activityPdfviewerV2Binding = activityPdfviewerV2Binding2;
            }
            SomaProgressBar somaProgressBar = activityPdfviewerV2Binding.ToggleMessageCompanion;
            somaProgressBar.setStep(1);
            Intrinsics.checkNotNull(somaProgressBar);
            SomaProgressBar somaProgressBar2 = somaProgressBar;
            if (zBooleanValue) {
                i = 0;
            } else {
                int i7 = WakelockPlusApiCodec + 69;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
                int i8 = i7 % 2;
                i = 8;
            }
            somaProgressBar2.setVisibility(i);
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 37;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
            int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[18]), (byte) (-bArr[34]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, iResolveSizeAndState, packedPositionType, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_completed).substring(0, 11).length() - 98), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(14) + 2035236588, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_before).substring(0, 10).codePointAt(5) - 32), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 132, 174363128 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((short) (47 - (ViewConfiguration.getTapTimeout() >> 16)), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 2035236690, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_screening_text).substring(9, 10).codePointAt(0) - 32), (-114) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_paused).substring(0, 14).codePointAt(1) + 174363039, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
            int mirror = AndroidCharacter.getMirror('0') + 824;
            int i4 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 35;
            Object[] objArr5 = new Object[1];
            a(r15[15], r15[22], (byte) (-$$a[23]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, mirror, i4, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c2 = (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)));
                int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 872;
                int capsMode = 35 - TextUtils.getCapsMode("", 0, 0);
                byte[] bArr2 = $$a;
                byte b = bArr2[8];
                byte b2 = bArr2[15];
                byte b3 = bArr2[24];
                Object[] objArr6 = new Object[1];
                a(b, b2, b3, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c2, maximumFlingVelocity, capsMode, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i7 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().uiMode;
            int i8 = (((691325478 + (((~(i7 | 701942138)) | (-453648395)) * (-465))) + ((701942138 | (~((-453648395) | i7))) * 930)) + ((i7 | (-302522369)) * 465)) - 1463549315;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((short) (32 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_share_sheet_copied_text).substring(0, 4).codePointAt(3) + 2035236590, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_ctrl_shortcut_label).substring(0, 5).length() - 5), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.zxing_button_ok).substring(0, 2).codePointAt(1) - 189, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 174363147, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.expand_button_title).substring(0, 1).length() - 38), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_paused).substring(0, 14).length() + 2035236680, (byte) (ViewConfiguration.getTouchSlop() >> 8), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 149, (ViewConfiguration.getEdgeSlop() >> 16) + 174363181, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {251051957};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", ""), (ViewConfiguration.getTouchSlop() >> 8) + 1188, 33 - (ViewConfiguration.getTapTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1463549315, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    int i11 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 871;
                    int trimmedLength = 35 - TextUtils.getTrimmedLength("");
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[8], bArr3[15], bArr3[24], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), i11, trimmedLength, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), ExpandableListView.getPackedPositionGroup(0L) + 1090, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 51), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cIndexOf2 = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                    int iResolveSizeAndState2 = 872 - View.resolveSizeAndState(0, 0, 0);
                    int iMakeMeasureSpec = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[8], bArr4[15], bArr4[24], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, iResolveSizeAndState2, iMakeMeasureSpec, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_headline).substring(6, 7).codePointAt(0) - 188), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).codePointAt(0) + 2035236601, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_meta_shortcut_label).substring(0, 5).codePointAt(4) - 43), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 149, ImageFormat.getBitsPerPixel(0) + 174363129, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((short) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(12) - 62), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(7) + 2035236576, (byte) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35), ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.screen_lock_prompt_message).substring(22, 24).length() + PaymentManager.ERROR_SPAY_RESET, 174363150 - Gravity.getAbsoluteGravity(0, 0), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c3 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                        int defaultSize = 35 - View.getDefaultSize(0, 0);
                        Object[] objArr16 = new Object[1];
                        a(r11[15], r11[22], (byte) (-$$a[23]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c3, scrollBarSize, defaultSize, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char capsMode2 = (char) TextUtils.getCapsMode("", 0, 0);
                        int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
                        int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr5[18]), (byte) (-bArr5[34]), bArr5[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(capsMode2, deadChar, tapTimeout, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i12 = ((int[]) objArr[3])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 == i12) {
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i14 = ((int[]) objArr[0])[0];
            int i15 = ((int[]) objArr[2])[0];
            int i16 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i17 = i14 + (-852659234) + (((~((-81920646) | (~iIdentityHashCode))) | (-1073669888)) * (-591)) + ((iIdentityHashCode | (-81920646)) * 591);
            int i18 = (i17 << 13) ^ i17;
            int i19 = i18 ^ (i18 >>> 17);
            ((int[]) objArr18[0])[0] = i19 ^ (i19 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i20 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
            WakelockPlusApiCodec = i20 % 128;
            int i21 = i20 % 2;
            for (String str : strArr3) {
                int i22 = WakelockPlusApiCodec + 55;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i22 % 128;
                int i23 = i22 % 2;
                arrayList.add(str);
            }
        }
        throw new RuntimeException(String.valueOf(i13));
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        PdfViewerV2Activity pdfViewerV2Activity = (PdfViewerV2Activity) objArr[0];
        Throwable th = (Throwable) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ColorUtilsCompanion(pdfViewerV2Activity, th);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 99;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        AdditionalResourcesVO additionalResourcesVO = (AdditionalResourcesVO) objArr[0];
        PdfViewerV2Activity pdfViewerV2Activity = (PdfViewerV2Activity) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(additionalResourcesVO, pdfViewerV2Activity);
                return null;
            }
            FlutterError(additionalResourcesVO, pdfViewerV2Activity);
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        PdfViewerV2Activity pdfViewerV2Activity = (PdfViewerV2Activity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(pdfViewerV2Activity, view);
        int i4 = WakelockPlusApiCodec + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        PdfViewerV2Activity pdfViewerV2Activity = (PdfViewerV2Activity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 109;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(pdfViewerV2Activity, view);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        PdfViewerV2Activity pdfViewerV2Activity = (PdfViewerV2Activity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(pdfViewerV2Activity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCodec + 19;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                return null;
            }
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static void IsEnabledMessageCompanion() {
        ToggleMessage = -379074640;
        Messages_gKt = 486320585;
        WakelockPlusApiCompanioncodec2 = -1706268501;
        ArtificialStackFrames = new byte[]{Ascii.GS, -25, -13, -30, 56, -107, -25, -16, -32, -23, -59, -60, -86, -29, 32, -103, -22, -23, -20, -35, -11, -36, 38, 113, 109, 126, 97, 100, 117, 92, 7, 104, 123, 108, 88, 126, 96, 39, 81, 106, 90, 99, ByteSourceJsonBootstrapper.UTF8_BOM_3, -66, 16, 98, 86, 110, -89, Ascii.SYN, 116, 78, 96, 39, -98, -94, -23, -72, -94, -113, -122, 76, -110, -120, -94, -109, -106, -98, -104};
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 95;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 97;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 15;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 == 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCodec + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion(PdfViewerV2Activity pdfViewerV2Activity, AdditionalResourcesVO additionalResourcesVO) {
        Object[] objArr = {pdfViewerV2Activity, additionalResourcesVO};
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        return (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), objArr, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 633026541, -633026541, iIsEnabledMessageCompanion);
    }

    private static /* synthetic */ void WakelockPlusApi(PdfViewerV2Activity pdfViewerV2Activity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(pdfViewerV2Activity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCodec + 89;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(PdfViewerV2Activity pdfViewerV2Activity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(pdfViewerV2Activity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(AdditionalResourcesVO additionalResourcesVO, PdfViewerV2Activity pdfViewerV2Activity, View view) {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        ColorUtils(ViewCounter.IsEnabledMessageCompanion(), new Object[]{additionalResourcesVO, pdfViewerV2Activity, view}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 1020279558, -1020279552, iIsEnabledMessageCompanion);
    }

    private static /* synthetic */ void IsEnabledMessage(PdfViewerV2Activity pdfViewerV2Activity, View view) {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        ColorUtils(ViewCounter.IsEnabledMessageCompanion(), new Object[]{pdfViewerV2Activity, view}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 1211023998, -1211023997, iIsEnabledMessageCompanion);
    }

    private final void FlutterError() {
        int iColorUtils = FixedIncomeTermFragment$$ExternalSyntheticLambda4.ColorUtils();
        ColorUtils(FixedIncomeTermFragment$$ExternalSyntheticLambda4.ColorUtils(), new Object[]{this}, ViewCounter.IsEnabledMessageCompanion(), FixedIncomeTermFragment$$ExternalSyntheticLambda4.ColorUtils(), 787441014, -787441009, iColorUtils);
    }

    private final void ColorUtilsCompanion(Throwable p0) {
        int length = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_screening_text).substring(9, 10).length() + 2066730813;
        ColorUtils(FixedIncomeTermFragment$$ExternalSyntheticLambda4.ColorUtils(), new Object[]{this, p0}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -312050888, 312050891, length);
    }

    public static /* synthetic */ void FlutterError(AdditionalResourcesVO additionalResourcesVO, PdfViewerV2Activity pdfViewerV2Activity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 17;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        ColorUtils(ViewCounter.IsEnabledMessageCompanion(), new Object[]{additionalResourcesVO, pdfViewerV2Activity, view}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 1020279558, -1020279552, iIsEnabledMessageCompanion);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 75;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(PdfViewerV2Activity pdfViewerV2Activity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 67;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(pdfViewerV2Activity);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 41;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(PdfViewerV2Activity pdfViewerV2Activity, View view) {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        ColorUtils(ViewCounter.IsEnabledMessageCompanion(), new Object[]{pdfViewerV2Activity, view}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 107171187, -107171183, iIsEnabledMessageCompanion);
    }

    public static /* synthetic */ void ColorUtils(PdfViewerV2Activity pdfViewerV2Activity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        ColorUtils(ViewCounter.IsEnabledMessageCompanion(), new Object[]{pdfViewerV2Activity, view}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 1211023998, -1211023997, iIsEnabledMessageCompanion);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 49;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 55 / 0;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(PdfViewerV2Activity pdfViewerV2Activity, OperationResult operationResult) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 3;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(pdfViewerV2Activity, operationResult);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit FlutterError(PdfViewerV2Activity pdfViewerV2Activity, AdditionalResourcesVO additionalResourcesVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 115;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        Unit unit = (Unit) ColorUtils(ViewCounter.IsEnabledMessageCompanion(), new Object[]{pdfViewerV2Activity, additionalResourcesVO}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 633026541, -633026541, iIsEnabledMessageCompanion);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 57;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(PdfViewerV2Activity pdfViewerV2Activity, Throwable th) {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        ColorUtils(ViewCounter.IsEnabledMessageCompanion(), new Object[]{pdfViewerV2Activity, th}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), 287845591, -287845584, iIsEnabledMessageCompanion);
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(PdfViewerV2Activity pdfViewerV2Activity, View view) {
        int iIsEnabledMessageCompanion = ViewCounter.IsEnabledMessageCompanion();
        ColorUtils(ViewCounter.IsEnabledMessageCompanion(), new Object[]{pdfViewerV2Activity, view}, ViewCounter.IsEnabledMessageCompanion(), ViewCounter.IsEnabledMessageCompanion(), -1580209823, 1580209825, iIsEnabledMessageCompanion);
    }
}
