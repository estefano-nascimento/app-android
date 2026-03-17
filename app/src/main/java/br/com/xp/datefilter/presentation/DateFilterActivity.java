package br.com.xp.datefilter.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import br.com.rico.mobile.R;
import br.com.xp.datefilter.databinding.DateFilterActivityBinding;
import br.com.xp.datefilter.presentation.model.DateFilterItem;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41;
import com.appsamurai.storyly.data.managers.network.g;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u001bR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0016\u0010\r\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u0016\u0010!\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010 "}, d2 = {"Lbr/com/xp/datefilter/presentation/DateFilterActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Messages_gKt", "ToggleMessageCompanion", "IsEnabledMessageCompanion", "Lbr/com/xp/datefilter/presentation/model/DateFilterItem;", "ColorUtilsCompanion", "()Lbr/com/xp/datefilter/presentation/model/DateFilterItem;", "", "FlutterError", "()Ljava/lang/String;", "IsEnabledMessage", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", "J", "ColorUtils", "Ljava/lang/String;", "Lbr/com/xp/datefilter/presentation/DateFilterItemAdapter;", "Lbr/com/xp/datefilter/presentation/DateFilterItemAdapter;", "Z", "Lbr/com/xp/datefilter/databinding/DateFilterActivityBinding;", "Lbr/com/xp/datefilter/databinding/DateFilterActivityBinding;", "ToggleMessage", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DateFilterActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static long Messages_gKt;
    private static int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public DateFilterItemAdapter IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public String IsEnabledMessage;
    public String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private DateFilterActivityBinding ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public long ColorUtils = 90;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;
    private static final byte[] $$c = {97, Ascii.DC4, Ascii.DC2, -95};
    private static final int $$d = ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {83, 112, 69, 120, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 237;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApi = 1;

    private static String $$e(int i, byte b, byte b2) {
        int i2 = 4 - (i * 3);
        byte[] bArr = $$c;
        int i3 = (b2 * 4) + 109;
        int i4 = b * 3;
        byte[] bArr2 = new byte[i4 + 1];
        int i5 = -1;
        if (bArr == null) {
            i2++;
            i3 = i2 + i3;
        }
        while (true) {
            int i6 = i3;
            int i7 = i2;
            i5++;
            bArr2[i5] = (byte) i6;
            if (i5 == i4) {
                return new String(bArr2, 0);
            }
            i2 = i7 + 1;
            i3 = i6 + bArr[i7];
        }
    }

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i4;
        int i8 = ~i;
        int i9 = (~(i7 | i8)) | (~(i7 | i5)) | (~(i8 | i5));
        int i10 = ~(i | i7);
        int i11 = i5 | i10 | (~(i8 | i4));
        int i12 = i5 + i4 + i3 + (1997535707 * i2) + (1930545336 * i6);
        int i13 = i12 * i12;
        int i14 = ((-1352905585) * i5) + 1468203008 + ((-417352845) * i4) + (i9 * 1679707278) + (1679707278 * i10) + ((-1679707278) * i11) + (1262354432 * i3) + ((-1408630784) * i2) + ((-2070937600) * i6) + (392888320 * i13);
        int i15 = (i5 * (-2054695253)) + 138751921 + (i4 * (-2054693473)) + (i9 * (-890)) + (i10 * (-890)) + (i11 * 890) + (i3 * (-2054694363)) + (i2 * 1502648999) + (i6 * 931574424) + (i13 * (-2139684864));
        int i16 = i14 + (i15 * i15 * (-174260224));
        return i16 != 1 ? i16 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r7 = 37 - r7
            int r0 = r6 + 10
            int r8 = r8 * 3
            int r8 = r8 + 67
            byte[] r1 = br.com.xp.datefilter.presentation.DateFilterActivity.$$a
            byte[] r0 = new byte[r0]
            int r6 = r6 + 9
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r6
            r8 = r7
            r4 = r2
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r7 = -r7
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.datefilter.presentation.DateFilterActivity.a(byte, short, byte, java.lang.Object[]):void");
    }

    /* JADX INFO: renamed from: br.com.xp.datefilter.presentation.DateFilterActivity$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/datefilter/presentation/DateFilterActivity$Companion_;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        ToggleMessage toggleMessage = new ToggleMessage();
        toggleMessage.IsEnabledMessage = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i3 = $11 + 71;
            $10 = i3 % 128;
            int i4 = i3 % 2;
            int i5 = toggleMessage.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (56295 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1479, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 36, -1078681797, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i5] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() ^ (Messages_gKt ^ (-6171705376137800136L));
                Object[] objArr3 = {toggleMessage, toggleMessage};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 704 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), ExpandableListView.getPackedPositionGroup(0L) + 35, 15601263, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils2).invoke(null, objArr3);
                int i6 = $11 + 21;
                $10 = i6 % 128;
                int i7 = i6 % 2;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr2 = new char[length];
        toggleMessage.IsEnabledMessageCompanion = 0;
        while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
            int i8 = $11 + 77;
            $10 = i8 % 128;
            int i9 = i8 % 2;
            cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
            Object[] objArr4 = {toggleMessage, toggleMessage};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-77753429);
            if (objColorUtils3 == null) {
                byte b5 = (byte) 0;
                byte b6 = b5;
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTouchSlop() >> 8), TextUtils.indexOf("", "", 0, 0) + 703, 35 - View.resolveSizeAndState(0, 0, 0), 15601263, false, $$e(b5, b6, (byte) (b6 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr2);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        DateFilterActivity dateFilterActivity = (DateFilterActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dateFilterActivity, "");
        dateFilterActivity.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static final void IsEnabledMessage(DateFilterActivity dateFilterActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dateFilterActivity, "");
        dateFilterActivity.Messages_gKt();
        dateFilterActivity.ColorUtils = 90L;
        DateFilterItemAdapter dateFilterItemAdapter = dateFilterActivity.IsEnabledMessageCompanion;
        if (dateFilterItemAdapter != null) {
            int i4 = WakelockPlusApiCompanion + 39;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                dateFilterItemAdapter.FlutterError(90L);
                int i5 = 5 / 0;
            } else {
                dateFilterItemAdapter.FlutterError(90L);
            }
        }
        DateFilterItemAdapter dateFilterItemAdapter2 = dateFilterActivity.IsEnabledMessageCompanion;
        if (dateFilterItemAdapter2 != null) {
            int i6 = WakelockPlusApiCompanion + 17;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            dateFilterItemAdapter2.notifyDataSetChanged();
            if (i7 == 0) {
                throw null;
            }
        }
    }

    private static final Unit IsEnabledMessage(DateFilterActivity dateFilterActivity, long j) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(dateFilterActivity, "");
            dateFilterActivity.Messages_gKt();
            dateFilterActivity.ColorUtils = j;
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(dateFilterActivity, "");
        dateFilterActivity.Messages_gKt();
        dateFilterActivity.ColorUtils = j;
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x059a A[PHI: r0
      0x059a: PHI (r0v111 android.os.Bundle) = (r0v110 android.os.Bundle), (r0v115 android.os.Bundle) binds: [B:60:0x0598, B:57:0x0591] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCreate(android.os.Bundle r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2075
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.datefilter.presentation.DateFilterActivity.onCreate(android.os.Bundle):void");
    }

    private static final void ColorUtils(DateFilterActivity dateFilterActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(dateFilterActivity, "");
            ColorUtils(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), g.IsEnabledMessageCompanion(), g.IsEnabledMessageCompanion(), 1281965270, -1281965269, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_title).substring(0, 5).codePointAt(0) - 902793774, new Object[]{dateFilterActivity});
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(dateFilterActivity, "");
        ColorUtils(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), g.IsEnabledMessageCompanion(), g.IsEnabledMessageCompanion(), 1281965270, -1281965269, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_title).substring(0, 5).codePointAt(0) - 902793774, new Object[]{dateFilterActivity});
        int i3 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        this.ColorUtilsCompanion = false;
        DateFilterActivityBinding dateFilterActivityBinding = this.ToggleMessage;
        DateFilterActivityBinding dateFilterActivityBinding2 = null;
        if (dateFilterActivityBinding == null) {
            int i5 = i3 + 117;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = WakelockPlusApiCompanion + 23;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            dateFilterActivityBinding = null;
        }
        dateFilterActivityBinding.Messages_gKt.setTypeface(Typeface.SANS_SERIF, 0);
        DateFilterActivityBinding dateFilterActivityBinding3 = this.ToggleMessage;
        if (dateFilterActivityBinding3 == null) {
            int i8 = WakelockPlusApiCompanion + 109;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            dateFilterActivityBinding3 = null;
        }
        dateFilterActivityBinding3.WakelockPlusApiCompanion.setVisibility(8);
        DateFilterActivityBinding dateFilterActivityBinding4 = this.ToggleMessage;
        if (dateFilterActivityBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            dateFilterActivityBinding2 = dateFilterActivityBinding4;
        }
        dateFilterActivityBinding2.ToggleMessage.setVisibility(8);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        DateFilterActivity dateFilterActivity = (DateFilterActivity) objArr[0];
        int i = 2 % 2;
        dateFilterActivity.ColorUtilsCompanion = true;
        DateFilterActivityBinding dateFilterActivityBinding = dateFilterActivity.ToggleMessage;
        Object obj = null;
        if (dateFilterActivityBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            dateFilterActivityBinding = null;
        }
        dateFilterActivityBinding.Messages_gKt.setTypeface(Typeface.SANS_SERIF, 1);
        DateFilterActivityBinding dateFilterActivityBinding2 = dateFilterActivity.ToggleMessage;
        if (dateFilterActivityBinding2 == null) {
            int i2 = WakelockPlusApi + 87;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            dateFilterActivityBinding2 = null;
        }
        dateFilterActivityBinding2.WakelockPlusApiCompanion.setVisibility(0);
        DateFilterActivityBinding dateFilterActivityBinding3 = dateFilterActivity.ToggleMessage;
        if (dateFilterActivityBinding3 == null) {
            int i3 = WakelockPlusApiCompanion + 85;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            dateFilterActivityBinding3 = null;
        }
        dateFilterActivityBinding3.ToggleMessage.setVisibility(0);
        DateFilterItemAdapter dateFilterItemAdapter = dateFilterActivity.IsEnabledMessageCompanion;
        if (dateFilterItemAdapter != null) {
            int i5 = WakelockPlusApiCompanion + 71;
            WakelockPlusApi = i5 % 128;
            if (i5 % 2 == 0) {
                dateFilterItemAdapter.FlutterError(-1L);
                throw null;
            }
            dateFilterItemAdapter.FlutterError(-1L);
        }
        DateFilterItemAdapter dateFilterItemAdapter2 = dateFilterActivity.IsEnabledMessageCompanion;
        if (dateFilterItemAdapter2 != null) {
            int i6 = WakelockPlusApi + 77;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                dateFilterItemAdapter2.notifyDataSetChanged();
                throw null;
            }
            dateFilterItemAdapter2.notifyDataSetChanged();
        }
        return null;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        DateFilterItem dateFilterItemColorUtilsCompanion = ColorUtilsCompanion();
        Intent intent = new Intent();
        intent.putExtra("returnValue", dateFilterItemColorUtilsCompanion);
        setResult(-1, intent);
        finish();
        int i2 = WakelockPlusApi + 51;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x008e, code lost:
    
        r3 = r17.ToggleMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0092, code lost:
    
        if (r3 != null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0094, code lost:
    
        r2 = r2 + 35;
        br.com.xp.datefilter.presentation.DateFilterActivity.WakelockPlusApi = r2 % 128;
        r2 = r2 % 2;
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x009f, code lost:
    
        r9 = r3.ToggleMessage.FlutterError();
        r2 = r17.ToggleMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a7, code lost:
    
        if (r2 != null) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00a9, code lost:
    
        r2 = br.com.xp.datefilter.presentation.DateFilterActivity.WakelockPlusApi + 15;
        br.com.xp.datefilter.presentation.DateFilterActivity.WakelockPlusApiCompanion = r2 % 128;
        r2 = r2 % 2;
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
        r2 = br.com.xp.datefilter.presentation.DateFilterActivity.WakelockPlusApi + 117;
        br.com.xp.datefilter.presentation.DateFilterActivity.WakelockPlusApiCompanion = r2 % 128;
        r2 = r2 % 2;
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00bf, code lost:
    
        r10 = (java.lang.String) br.com.xp.components.XPPeriodicView.IsEnabledMessage(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1058649016, com.xpinc.soma.progress.R.ColorUtilsCompanion(), new java.lang.Object[]{r2.ToggleMessage}, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1058649015, com.xpinc.soma.progress.R.ColorUtilsCompanion());
        r1 = r17.ToggleMessage;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00e4, code lost:
    
        if (r1 != null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00e6, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ea, code lost:
    
        r6 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00fa, code lost:
    
        return new br.com.xp.datefilter.presentation.model.DateFilterItem(r9, r10, 0, r6.ToggleMessage.IsEnabledMessage(), r17.ColorUtilsCompanion);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return new br.com.xp.datefilter.presentation.model.DateFilterItem((java.lang.String) ColorUtils(com.appsamurai.storyly.data.managers.network.g.IsEnabledMessageCompanion(), ((android.content.Context) java.lang.Class.forName("android.app.ActivityThread").getMethod("currentApplication", new java.lang.Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1451692059, ((android.content.Context) java.lang.Class.forName("android.app.ActivityThread").getMethod("currentApplication", new java.lang.Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1238578112, 1040607899, -1040607899, br.com.xpinc.stock.trading.newturbotrade.presentation.StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new java.lang.Object[]{r17}), IsEnabledMessage(), 0, (int) r17.ColorUtils, r17.ColorUtilsCompanion);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0018, code lost:
    
        if ((!r17.ColorUtilsCompanion) != true) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
    
        if (r17.ColorUtilsCompanion != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        r3 = (java.lang.Object[]) null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final br.com.xp.datefilter.presentation.model.DateFilterItem ColorUtilsCompanion() {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.datefilter.presentation.DateFilterActivity.ColorUtilsCompanion():br.com.xp.datefilter.presentation.model.DateFilterItem");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DateFilterActivity dateFilterActivity = (DateFilterActivity) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 21;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Calendar calendar = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar, "");
            String str = (String) KotlinExtensionsKt.ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{(Calendar) KotlinExtensionsKt.ColorUtilsCompanion(1746819896, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -1746819893, new Object[]{calendar, Integer.valueOf((int) dateFilterActivity.ColorUtils)})});
            int i3 = WakelockPlusApiCompanion + 15;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            return str;
        }
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "");
        throw null;
    }

    private static String IsEnabledMessage() {
        String str;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Calendar calendar = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar, "");
            str = (String) KotlinExtensionsKt.ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{calendar});
            int i3 = 60 / 0;
        } else {
            Calendar calendar2 = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar2, "");
            str = (String) KotlinExtensionsKt.ColorUtilsCompanion(446579001, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), -446578999, new Object[]{calendar2});
        }
        int i4 = WakelockPlusApiCompanion + 15;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onOptionsItemSelected_enter(item);
        try {
            Intrinsics.checkNotNullParameter(item, "");
            if (item.getItemId() == 16908332) {
                int i4 = WakelockPlusApi + 61;
                WakelockPlusApiCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    finish();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                finish();
            }
            return super.onOptionsItemSelected(item);
        } finally {
            Callback.onOptionsItemSelected_exit();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
            int i2 = 872 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[23], bArr[34], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, i2, iNormalizeMetaState, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(47777 - View.resolveSizeAndState(0, 0, 0), new char[]{63890, 17212, 36053, 54882, 4888, 23743, 42577, 58298, 11412, 30249, 45975, 64843, 17926, 33709, 52553, 5881, 21390, 40193, 59085, 8303, 27908, 46765}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 16182, new char[]{63894, 50856, 34812, 17446, 1372, 50565, 33501, 17184, '.', 49533, 33209, 20186, 3854, 52309, 35988}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) TextUtils.indexOf("", "");
            int keyRepeatDelay2 = 872 - (ViewConfiguration.getKeyRepeatDelay() >> 16);
            int i3 = 36 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
            byte b = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, r17[29], b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, keyRepeatDelay2, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = WakelockPlusApi + 75;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c = (char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int scrollBarSize = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
                int threadPriority = 35 - ((Process.getThreadPriority(0) + 20) >> 6);
                byte[] bArr2 = $$a;
                byte b2 = bArr2[18];
                byte b3 = bArr2[15];
                byte b4 = bArr2[11];
                Object[] objArr6 = new Object[1];
                a(b2, b3, b4, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, scrollBarSize, threadPriority, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ~Process.myPid();
            int i9 = (-727019716) + (((-3) | i8) * 494) + (((~(i8 | 1014950209)) | (-874309891)) * 494) + 2032517384;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_switch_to_day_selection).substring(23, 24).codePointAt(0) - 30, new char[]{63897, 63888, 63873, 63892, 63957, 63893, 63902, 63891, 63876, 63951, 63924, 63900, 63896, 63901, 63882, 63872}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_meta_shortcut_label).substring(0, 5).codePointAt(3) + 34386, new char[]{63898, 32548, 62704, 28036, 58187, 22757, 53685, 22383, 52259, 17881, 47998, 12330, 43476, 11915, 42077, 7659}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1322868557};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), (ViewConfiguration.getScrollBarSize() >> 8) + 1188, 33 - Color.argb(0, 0, 0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 2032517384, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf2 = (char) TextUtils.indexOf("", "");
                    int i12 = (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 871;
                    int doubleTapTimeout = 35 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[18], bArr3[15], bArr3[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, i12, doubleTapTimeout, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), (Process.myPid() >> 22) + 1090, 52 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
                    int scrollDefaultDelay = 35 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[18], bArr4[15], bArr4[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), scrollBarFadeDuration, scrollDefaultDelay, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(AndroidCharacter.getMirror('0') + 47729, new char[]{63890, 17212, 36053, 54882, 4888, 23743, 42577, 58298, 11412, 30249, 45975, 64843, 17926, 33709, 52553, 5881, 21390, 40193, 59085, 8303, 27908, 46765}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(16183 - (ViewConfiguration.getFadingEdgeLength() >> 16), new char[]{63894, 50856, 34812, 17446, 1372, 50565, 33501, 17184, '.', 49533, 33209, 20186, 3854, 52309, 35988}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cIndexOf3 = (char) TextUtils.indexOf("", "", 0);
                        int i13 = (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 871;
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 35;
                        byte b5 = $$a[15];
                        Object[] objArr16 = new Object[1];
                        a(b5, r13[29], b5, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf3, i13, packedPositionGroup, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cMyPid = (char) (Process.myPid() >> 22);
                        int iBlue = 872 - Color.blue(0);
                        int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr5[23], bArr5[34], bArr5[18], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, iBlue, maximumDrawingCacheSize, 573025130, false, (String) objArr17[0], null);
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
        int i14 = ((int[]) objArr[3])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 == i14) {
            int i16 = WakelockPlusApi + 77;
            WakelockPlusApiCompanion = i16 % 128;
            int i17 = i16 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[2])[0];
            int i20 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i21 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().mcc;
            int i22 = ~i21;
            int i23 = i18 + (((~((-490398332) | i22)) | (~((-665192202) | i21)) | (~(i22 | 665192201))) * 959) + 175852940 + (((~(i21 | 665192201)) | (~(i22 | (-665192202))) | (~((-490398332) | i21))) * 959);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr18[0])[0] = i25 ^ (i25 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            for (String str : strArr3) {
                arrayList.add(str);
            }
        }
        Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i26 = ((int[]) objArr[0])[0];
        int i27 = ((int[]) objArr[2])[0];
        int i28 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int i29 = i26 + 272021644 + ((~((~elapsedCpuTime) | (-33556089))) * 433) + (((~((-1038012807) | elapsedCpuTime)) | (-117577727)) * (-433)) + (((~(elapsedCpuTime | (-117577727))) | (-1071568895)) * 433);
        int i30 = (i29 << 13) ^ i29;
        int i31 = i30 ^ (i30 >>> 17);
        ((int[]) objArr19[0])[0] = i31 ^ (i31 << 5);
        int i32 = WakelockPlusApiCompanion + 49;
        WakelockPlusApi = i32 % 128;
        int i33 = i32 % 2;
    }

    static void ColorUtils() {
        Messages_gKt = 8068814724527484875L;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 == 0) {
            int i4 = 7 / 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        ColorUtils(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), g.IsEnabledMessageCompanion(), g.IsEnabledMessageCompanion(), 1281965270, -1281965269, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_title).substring(0, 5).codePointAt(0) - 902793774, new Object[]{this});
    }

    private static final void IsEnabledMessageCompanion(DateFilterActivity dateFilterActivity) {
        ColorUtils(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -415401797, 415401799, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{dateFilterActivity});
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(DateFilterActivity dateFilterActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(dateFilterActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 47;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void FlutterError(DateFilterActivity dateFilterActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(dateFilterActivity);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 51;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(DateFilterActivity dateFilterActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 87;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), -415401797, 415401799, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{dateFilterActivity});
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanion + 37;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final String FlutterError() {
        return (String) ColorUtils(g.IsEnabledMessageCompanion(), 1451692059 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 1238578112, 1040607899, -1040607899, StockTurboTradingViewModel$$ExternalSyntheticLambda41.IsEnabledMessageCompanion(), new Object[]{this});
    }

    static {
        WakelockPlusApiCodec = 1;
        ColorUtils();
        INSTANCE = new Companion(null);
        int i = ToggleMessage + 7;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$rPrPjldV9ZvAjoxtVkSuCngrHdM(DateFilterActivity dateFilterActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(dateFilterActivity, view);
        int i4 = WakelockPlusApiCompanion + 25;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$oPZjJTsE_Be1a_7DmCeIN12ybho(DateFilterActivity dateFilterActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(dateFilterActivity, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$bTL6Dh3kFFuaP5sv4DKvvXpuxtg(DateFilterActivity dateFilterActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(dateFilterActivity, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$_viQxEERNICx5ICImYJQL_6oMeQ(DateFilterActivity dateFilterActivity, long j) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(dateFilterActivity, j);
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        return unitIsEnabledMessage;
    }
}
