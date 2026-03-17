package br.com.xpinc.soma.chart.barchart.adapter;

import android.graphics.RectF;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineState;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO;
import br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.ui.common.PresentationObserver;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u0000 '2\u00020\u0001:\u0002('B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0014¢\u0006\u0004\b\u0018\u0010\u0003R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198'X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u001dR*\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068\u0017@WX\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u000b\"\u0004\b\t\u0010 R\"\u0010\u0007\u001a\u00020\u00118\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010!\u001a\u0004\b\u0007\u0010\"\"\u0004\b\r\u0010#R\u001a\u0010\t\u001a\u00020\u00068\u0017X\u0097D¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\u000bR6\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0007@EX\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b\u0012\u0010\u001b\"\u0004\b\u0007\u0010&"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "", "<init>", "()V", "", "p0", "", "FlutterError", "(I)F", "IsEnabledMessageCompanion", "WakelockPlusApi", "()F", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineState;", "IsEnabledMessage", "(I)Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineState;", "Messages_gKt", "()I", "", "ColorUtils", "(I)Z", "", "ToggleMessage", "()Ljava/lang/String;", "", "WakelockPlusApiCompanion", "", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineVO;", "()Ljava/util/List;", "Landroid/graphics/RectF;", "()Landroid/graphics/RectF;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "(F)V", "Z", "()Z", "(Z)V", "ToggleMessageCompanion", "Ljava/util/List;", "(Ljava/util/List;)V", "Companion", "SomaBarChartAdapterFactory"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaBarChartAdapter {
    private static final Companion Companion;
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private float ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private List<SomaBarChartLineVO> ToggleMessageCompanion = CollectionsKt.emptyList();

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i5;
        int i8 = ~i6;
        int i9 = (~((~i) | i8)) | i7;
        int i10 = i5 | i8;
        int i11 = (~(i | i7 | i8)) | (~(i6 | i5));
        int i12 = i6 + i5 + i2 + (2049387148 * i4) + ((-609071723) * i3);
        int i13 = i12 * i12;
        int i14 = ((1483459036 * i6) - 1284505600) + (2005429323 * i5) + (i9 * 1605645861) + (1083675574 * i10) + (1605645861 * i11) + ((-1205862400) * i2) + ((-243269632) * i4) + ((-895483904) * i3) + ((-1334837248) * i13);
        int i15 = ((i6 * 335895516) - 1139737737) + (i5 * 335898315) + (i9 * 933) + (i10 * (-1866)) + (i11 * 933) + (i2 * 335896449) + (i4 * (-616405876)) + (i3 * 126640917) + (i13 * 2020605952);
        return i14 + ((i15 * i15) * (-544210944)) != 1 ? IsEnabledMessage(objArr) : ColorUtils(objArr);
    }

    public abstract float FlutterError(int p0);

    public abstract List<SomaBarChartLineVO> IsEnabledMessage();

    public abstract float IsEnabledMessageCompanion(int p0);

    public abstract RectF IsEnabledMessageCompanion();

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        boolean z = false;
        SomaBarChartAdapter somaBarChartAdapter = (SomaBarChartAdapter) objArr[0];
        float fFloatValue = ((Number) objArr[1]).floatValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 71;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        somaBarChartAdapter.ColorUtils = fFloatValue;
        if (fFloatValue == 0.0f) {
            z = true;
        } else {
            int i5 = i2 + 9;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
        }
        somaBarChartAdapter.IsEnabledMessage(!z);
        return null;
    }

    public final float WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = this.ToggleMessageCompanion.iterator();
        float fMax = -3.4028235E38f;
        while (it.hasNext()) {
            fMax = Math.max(((SomaBarChartLineVO) it.next()).getValue(), fMax);
        }
        int i4 = WakelockPlusApiCompanion + 23;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return fMax;
    }

    private SomaBarChartLineState IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        SomaBarChartLineState state = this.ToggleMessageCompanion.get(p0).getState();
        int i4 = WakelockPlusApiCompanion + 115;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
        return state;
    }

    public final int Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ToggleMessageCompanion.size();
        int i4 = WakelockPlusApiCompanion + 21;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return size;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        boolean z = false;
        SomaBarChartAdapter somaBarChartAdapter = (SomaBarChartAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (somaBarChartAdapter.IsEnabledMessage(iIntValue) != SomaBarChartLineState.FlutterError) {
            int i4 = Messages_gKt + 69;
            int i5 = i4 % 128;
            WakelockPlusApiCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 67;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            z = true;
        }
        int i9 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i9 % 128;
        int i10 = i9 % 2;
        return Boolean.valueOf(z);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter$SomaBarChartAdapterFactory;", "", "<init>", "()V", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;", "p0", "", "Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartLineVO;", "p1", "", "p2", "Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/soma/chart/barchart/vo/SomaBarChartOrientation;Ljava/util/List;F)Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SomaBarChartAdapterFactory {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
        
            throw new kotlin.NoWhenBranchMatchedException();
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            r3 = new br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartVerticalAdapter(r4, r5);
            r4 = br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.ColorUtils + 3;
            br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.IsEnabledMessage = r4 % 128;
            r4 = r4 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
        
            return r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
        
            return new br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartHorizontalAdapter(r4, r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x001e, code lost:
        
            if (r3 != 0) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0030, code lost:
        
            if (r3 != 1) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
        
            if (r3 != 2) goto L11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter IsEnabledMessageCompanion(br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation r3, java.util.List<br.com.xpinc.soma.chart.barchart.vo.SomaBarChartLineVO> r4, float r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.IsEnabledMessage
                int r1 = r1 + 111
                int r2 = r1 % 128
                br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.ColorUtils = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 != 0) goto L21
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                int[] r1 = br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.WhenMappings.$EnumSwitchMapping$0
                int r3 = r3.ordinal()
                r3 = r1[r3]
                if (r3 == 0) goto L42
                goto L32
            L21:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                int[] r1 = br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.WhenMappings.$EnumSwitchMapping$0
                int r3 = r3.ordinal()
                r3 = r1[r3]
                r1 = 1
                if (r3 == r1) goto L42
            L32:
                if (r3 != r0) goto L3c
                br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartHorizontalAdapter r3 = new br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartHorizontalAdapter
                r3.<init>(r4, r5)
                br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter r3 = (br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter) r3
                goto L52
            L3c:
                kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
                r3.<init>()
                throw r3
            L42:
                br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartVerticalAdapter r3 = new br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartVerticalAdapter
                r3.<init>(r4, r5)
                br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter r3 = (br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter) r3
                int r4 = br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.ColorUtils
                int r4 = r4 + 3
                int r5 = r4 % 128
                br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.IsEnabledMessage = r5
                int r4 = r4 % r0
            L52:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.SomaBarChartAdapterFactory.IsEnabledMessageCompanion(br.com.xpinc.soma.chart.barchart.vo.SomaBarChartOrientation, java.util.List, float):br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter");
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtils = 1;
            private static int FlutterError;

            static {
                int[] iArr = new int[SomaBarChartOrientation.values().length];
                try {
                    iArr[SomaBarChartOrientation.IsEnabledMessage.ordinal()] = 1;
                    int i = 2 % 2;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SomaBarChartOrientation.IsEnabledMessageCompanion.ordinal()] = 2;
                    int i2 = FlutterError + 75;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    int i4 = 2 % 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int i5 = ColorUtils + 117;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 11 / 0;
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/soma/chart/barchart/adapter/SomaBarChartAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14 */
    public final String ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = this.ToggleMessageCompanion.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        int i4 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        Object next = it.next();
        while (it.hasNext()) {
            int i6 = WakelockPlusApiCompanion + 81;
            Messages_gKt = i6 % 128;
            if (i6 % 2 != 0) {
                SomaBarChartLineVO somaBarChartLineVO = (SomaBarChartLineVO) it.next();
                ((SomaBarChartLineVO) next).getLabel().length();
                somaBarChartLineVO.getLabel().length();
                throw null;
            }
            SomaBarChartLineVO somaBarChartLineVO2 = (SomaBarChartLineVO) it.next();
            next = (SomaBarChartLineVO) next;
            if (next.getLabel().length() <= somaBarChartLineVO2.getLabel().length()) {
                int i7 = Messages_gKt + 5;
                WakelockPlusApiCompanion = i7 % 128;
                int i8 = i7 % 2;
                next = somaBarChartLineVO2;
            }
        }
        return ((SomaBarChartLineVO) next).getLabel();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void WakelockPlusApiCompanion() {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.chart.barchart.adapter.SomaBarChartAdapter.WakelockPlusApiCompanion():void");
    }

    private void IsEnabledMessage(boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = z;
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
    }

    protected final void FlutterError(List<SomaBarChartLineVO> list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.ToggleMessageCompanion = list;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(float f) {
        ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -55275861, 55275862, new Object[]{this, Float.valueOf(f)});
    }

    public final boolean ColorUtils(int p0) {
        return ((Boolean) ColorUtils(PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), PresentationObserver.Companion.IsEnabledMessageCompanion(), -1935953823, 1935953823, new Object[]{this, Integer.valueOf(p0)})).booleanValue();
    }

    public float ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        throw null;
    }

    public final List<SomaBarChartLineVO> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 67;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        List<SomaBarChartLineVO> list = this.ToggleMessageCompanion;
        int i5 = i2 + 55;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final float ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        float f = this.ColorUtils;
        int i5 = i3 + 43;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 37;
        ToggleMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
