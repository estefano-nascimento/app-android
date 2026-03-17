package br.com.xp.components.keyboard.view;

import android.view.View;
import android.widget.BaseAdapter;
import android.widget.TextView;
import br.com.xp.components.XPBaseButton;
import br.com.xp.components.keyboard.model.Key;
import br.com.xp.xpviewcomponents.R;
import br.com.xp.xpviewcomponents.databinding.LoginLegacyButtonXpBinding;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.callback.Callback;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 02\u00020\u0001:\u00010BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010 J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010!R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u0011\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\u0006\n\u0004\b\u001c\u0010(R\u0014\u0010\u001e\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010(R\u0016\u0010*\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010)R\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010."}, d2 = {"Lbr/com/xp/components/keyboard/view/KeyAdapter;", "Landroid/widget/BaseAdapter;", "Landroid/view/View;", "p0", "", "Lbr/com/xp/components/keyboard/model/Key;", "p1", "Lbr/com/xp/components/keyboard/view/KeyAdapterListener;", "p2", "", "p3", "p4", "p5", "<init>", "(Landroid/view/View;Ljava/util/List;Lbr/com/xp/components/keyboard/view/KeyAdapterListener;IILjava/lang/Integer;)V", "getCount", "()I", "ColorUtils", "(I)Lbr/com/xp/components/keyboard/model/Key;", "", "getItemId", "(I)J", "Landroid/view/ViewGroup;", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "", "ColorUtilsCompanion", "(Landroid/view/View;I)V", "FlutterError", "Landroid/widget/TextView;", "IsEnabledMessage", "(Landroid/widget/TextView;I)V", "(Landroid/widget/TextView;)V", "()V", "WakelockPlusApiCompanion", "Landroid/view/View;", "ToggleMessage", "Ljava/util/List;", "Lbr/com/xp/components/keyboard/view/KeyAdapterListener;", "IsEnabledMessageCompanion", "I", "Ljava/lang/Integer;", "Messages_gKt", "ToggleMessageCompanion", "Lbr/com/xp/components/keyboard/model/Key;", "", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApi", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class KeyAdapter extends BaseAdapter {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final KeyAdapterListener IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Integer Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private List<Key> FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Key WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final View ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~(i7 | i);
        int i9 = (~(i7 | i6)) | i8;
        int i10 = ~i;
        int i11 = ~i6;
        int i12 = i9 | (~(i10 | i11 | i3));
        int i13 = ~(i7 | i10 | i11);
        int i14 = i10 | i3;
        int i15 = (~(i6 | i14)) | i13;
        int i16 = (~i14) | i8;
        int i17 = i3 + i + i2 + ((-327997910) * i5) + ((-604038433) * i4);
        int i18 = i17 * i17;
        int i19 = ((i3 * 234895570) - 128974848) + (234895570 * i) + (i12 * 695176798) + (695176798 * i15) + ((-347588399) * i16) + (582483968 * i2) + (36700160 * i5) + ((-297271296) * i4) + (1302134784 * i18);
        int i20 = (i3 * (-238133666)) + 182491156 + (i * (-238133666)) + (i12 * (-1294)) + (i15 * (-1294)) + (i16 * 647) + (i2 * (-238134313)) + (i5 * (-1022231738)) + (i4 * 4118089) + (i18 * (-35979264));
        int i21 = i19 + (i20 * i20 * 1404239872);
        return i21 != 1 ? i21 != 2 ? IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ KeyAdapter(View view, List list, KeyAdapterListener keyAdapterListener, int i, int i2, Integer num, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 32) != 0) {
            int i4 = WakelockPlusApi + 121;
            int i5 = i4 % 128;
            Messages_gKt = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 107;
            WakelockPlusApi = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
            num = null;
        }
        this(view, list, keyAdapterListener, i, i2, num);
    }

    @Override // android.widget.Adapter
    public final /* synthetic */ Object getItem(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 1;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        Key keyColorUtils = ColorUtils(i);
        if (i4 == 0) {
            int i5 = 16 / 0;
        }
        return keyColorUtils;
    }

    public KeyAdapter(View view, List<Key> list, KeyAdapterListener keyAdapterListener, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(keyAdapterListener, "");
        this.ColorUtilsCompanion = view;
        this.FlutterError = list;
        this.IsEnabledMessageCompanion = keyAdapterListener;
        this.ColorUtils = i;
        this.IsEnabledMessage = i2;
        this.Messages_gKt = num;
        Key key = new Key("-1", CollectionsKt.listOf((Object[]) new Integer[]{-1, -1}));
        this.WakelockPlusApiCompanion = key;
        List mutableList = CollectionsKt.toMutableList((Collection) this.FlutterError);
        mutableList.add(this.FlutterError.size(), key);
        this.FlutterError = CollectionsKt.toList(mutableList);
        ColorUtilsCompanion();
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/keyboard/view/KeyAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int size = this.FlutterError.size();
        int i4 = WakelockPlusApi + 39;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return size;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Key ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 27;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError.get(p0);
        }
        int i3 = 60 / 0;
        return this.FlutterError.get(p0);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0057 A[PHI: r7
      0x0057: PHI (r7v4 android.view.View) = (r7v1 android.view.View), (r7v5 android.view.View) binds: [B:8:0x0048, B:5:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004a A[PHI: r7
      0x004a: PHI (r7v2 android.view.View) = (r7v1 android.view.View), (r7v5 android.view.View) binds: [B:8:0x0048, B:5:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View getView(int r5, android.view.View r6, android.view.ViewGroup r7) {
        /*
            r4 = this;
            r6 = 2
            int r0 = r6 % r6
            int r0 = br.com.xp.components.keyboard.view.KeyAdapter.Messages_gKt
            int r0 = r0 + 47
            int r1 = r0 % 128
            br.com.xp.components.keyboard.view.KeyAdapter.WakelockPlusApi = r1
            int r0 = r0 % r6
            r1 = 0
            java.lang.String r2 = ""
            if (r0 == 0) goto L2e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            android.view.View r0 = r4.ColorUtilsCompanion
            android.content.Context r0 = r0.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r3 = r4.ColorUtils
            android.view.View r7 = r0.inflate(r3, r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2)
            int r0 = r4.ColorUtils
            int r2 = br.com.xp.xpviewcomponents.R.layout.ICustomTabsCallbackStub
            if (r0 != r2) goto L57
            goto L4a
        L2e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r2)
            android.view.View r0 = r4.ColorUtilsCompanion
            android.content.Context r0 = r0.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r3 = r4.ColorUtils
            android.view.View r7 = r0.inflate(r3, r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r2)
            int r0 = r4.ColorUtils
            int r2 = br.com.xp.xpviewcomponents.R.layout.ICustomTabsCallbackStub
            if (r0 != r2) goto L57
        L4a:
            r4.FlutterError(r7, r5)
            int r5 = br.com.xp.components.keyboard.view.KeyAdapter.Messages_gKt
            int r5 = r5 + 15
            int r0 = r5 % 128
            br.com.xp.components.keyboard.view.KeyAdapter.WakelockPlusApi = r0
            int r5 = r5 % r6
            goto L5a
        L57:
            r4.ColorUtilsCompanion(r7, r5)
        L5a:
            int r5 = br.com.xp.components.keyboard.view.KeyAdapter.Messages_gKt
            int r5 = r5 + 81
            int r0 = r5 % 128
            br.com.xp.components.keyboard.view.KeyAdapter.WakelockPlusApi = r0
            int r5 = r5 % r6
            if (r5 == 0) goto L68
            r5 = 92
            int r5 = r5 / r1
        L68:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.keyboard.view.KeyAdapter.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        KeyAdapter keyAdapter = (KeyAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(keyAdapter, "");
        view.performHapticFeedback(1);
        keyAdapter.IsEnabledMessageCompanion.ColorUtils(iIntValue);
        int i4 = WakelockPlusApi + 5;
        Messages_gKt = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(KeyAdapter keyAdapter, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(keyAdapter, "");
            view.performHapticFeedback(0);
        } else {
            Intrinsics.checkNotNullParameter(keyAdapter, "");
            view.performHapticFeedback(1);
        }
        keyAdapter.IsEnabledMessageCompanion.ColorUtilsCompanion();
        int i3 = Messages_gKt + 83;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ColorUtilsCompanion(KeyAdapter keyAdapter, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(keyAdapter, "");
        view.performHapticFeedback(1);
        keyAdapter.IsEnabledMessageCompanion.ColorUtilsCompanion();
        int i4 = WakelockPlusApi + 19;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(View p0, final int p1) {
        TextView textView;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        XPBaseButton xPBaseButton = (XPBaseButton) p0.findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi216);
        xPBaseButton.setButtonTextStyle(this.IsEnabledMessage);
        LoginLegacyButtonXpBinding loginLegacyButtonXpBindingFlutterError = xPBaseButton.FlutterError();
        if (loginLegacyButtonXpBindingFlutterError != null && (textView = loginLegacyButtonXpBindingFlutterError.ColorUtils) != null) {
            IsEnabledMessage(textView);
        }
        if (p1 != 5) {
            String string = p0.getContext().getString(R.string.ColorUtilsCompanion, this.FlutterError.get(p1).getOptions().get(0), this.FlutterError.get(p1).getOptions().get(1));
            Intrinsics.checkNotNullExpressionValue(string, "");
            xPBaseButton.setButtonText(string);
            xPBaseButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.keyboard.view.KeyAdapter$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = FlutterError + 115;
                    IsEnabledMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    KeyAdapter.$r8$lambda$N4_iHTNRVfROldOFA4zk1i5v8bg(this.ColorUtils, p1, view);
                    int i7 = IsEnabledMessageCompanion + 115;
                    FlutterError = i7 % 128;
                    if (i7 % 2 != 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
        } else {
            if (Integer.valueOf(this.ColorUtils).equals(Integer.valueOf(R.layout.ICustomTabsCallback))) {
                xPBaseButton.setButtonIcon(R.drawable.ToggleMessage);
            } else {
                xPBaseButton.setButtonIcon(R.drawable.Messages_gKt);
            }
            xPBaseButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.keyboard.view.KeyAdapter$$ExternalSyntheticLambda1
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 5;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    KeyAdapter.$r8$lambda$B_SPMpguW8wFRhYe9tn_4oeKOnc(this.ColorUtilsCompanion, view);
                    int i7 = IsEnabledMessage + 65;
                    ColorUtils = i7 % 128;
                    if (i7 % 2 == 0) {
                        int i8 = 81 / 0;
                    }
                }
            });
            xPBaseButton.findViewById(R.id.ICustomTabsCallbackStubProxy).setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.keyboard.view.KeyAdapter$$ExternalSyntheticLambda2
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = 2 % 2;
                    int i5 = ColorUtils + 85;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    KeyAdapter.$r8$lambda$O79_NSFLLjfSgHVZFIHqKqVv57U(this.IsEnabledMessageCompanion, view);
                    int i7 = ColorUtils + 95;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                }
            });
        }
        xPBaseButton.setButtonTextAllCaps(false);
        int i4 = WakelockPlusApi + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00ce, code lost:
    
        if (r1 == null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x00d0, code lost:
    
        r4.setTextColor(r1.intValue());
        r1 = br.com.xp.components.keyboard.view.KeyAdapter.WakelockPlusApi + 61;
        br.com.xp.components.keyboard.view.KeyAdapter.Messages_gKt = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x00e2, code lost:
    
        if ((r1 % 2) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00e4, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00e5, code lost:
    
        r1 = null;
        r1.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00e9, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00ea, code lost:
    
        r8.setImageDrawable(androidx.core.content.ContextCompat.getDrawable(r17.ColorUtilsCompanion.getContext(), br.com.xp.xpviewcomponents.R.drawable.ToggleMessage));
        r4.setText("");
        r4.setContentDescription(r17.ColorUtilsCompanion.getContext().getString(br.com.xp.xpviewcomponents.R.string.ColorUtils));
        r1 = br.com.xp.components.keyboard.view.KeyAdapter.Messages_gKt + 67;
        br.com.xp.components.keyboard.view.KeyAdapter.WakelockPlusApi = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0118, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0053, code lost:
    
        if (r19 != 2) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0092, code lost:
    
        if (r19 != 5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0094, code lost:
    
        r1 = r18.getContext().getString(br.com.xp.xpviewcomponents.R.string.ColorUtilsCompanion, r17.FlutterError.get(r19).getOptions().get(0), r17.FlutterError.get(r19).getOptions().get(1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, "");
        r4.setText(r1);
        r1 = r17.Messages_gKt;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError(android.view.View r18, int r19) {
        /*
            Method dump skipped, instruction units count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.keyboard.view.KeyAdapter.FlutterError(android.view.View, int):void");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        TextView textView = (TextView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (iIntValue == 0) {
            textView.setTypeface(null, 1);
            return null;
        }
        textView.setTypeface(null, 0);
        int i3 = WakelockPlusApi + 91;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private final void IsEnabledMessage(TextView p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        if (this.WakelockPlusApi >= 1.1f) {
            p0.setLetterSpacing(-0.04f);
            int i4 = Messages_gKt + 45;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 5;
            }
        }
        int i6 = Messages_gKt + 63;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 111;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApi = this.ColorUtilsCompanion.getContext().getResources().getConfiguration().fontScale;
        int i4 = WakelockPlusApi + 97;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 45 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        KeyAdapter keyAdapter = (KeyAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(-1727137658, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), 1727137660, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), new Object[]{keyAdapter, Integer.valueOf(iIntValue), view}, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion());
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 19;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Override // android.widget.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 119;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 19;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return 0L;
    }

    private static void IsEnabledMessage(TextView p0, int p1) {
        IsEnabledMessage(-1857544871, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), 1857544871, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), new Object[]{p0, Integer.valueOf(p1)}, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion());
    }

    private static /* synthetic */ void ColorUtils(KeyAdapter keyAdapter, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(keyAdapter, view);
                Callback.onClick_exit();
            } else {
                ColorUtilsCompanion(keyAdapter, view);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(KeyAdapter keyAdapter, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(keyAdapter, view);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 79;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 60 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static final void ColorUtilsCompanion(KeyAdapter keyAdapter, int i, View view) {
        IsEnabledMessage(-1727137658, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), 1727137660, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), new Object[]{keyAdapter, Integer.valueOf(i), view}, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion());
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ArtificialStackFrames + 13;
        WakelockPlusApiCodec = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$O79_NSFLLjfSgHVZFIHqKqVv57U(KeyAdapter keyAdapter, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(keyAdapter, view);
        if (i3 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$N4_iHTNRVfROldOFA4zk1i5v8bg(KeyAdapter keyAdapter, int i, View view) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 97;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage(1060287418, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), -1060287417, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), new Object[]{keyAdapter, Integer.valueOf(i), view}, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion());
        int i5 = Messages_gKt + 123;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void $r8$lambda$B_SPMpguW8wFRhYe9tn_4oeKOnc(KeyAdapter keyAdapter, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(keyAdapter, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
