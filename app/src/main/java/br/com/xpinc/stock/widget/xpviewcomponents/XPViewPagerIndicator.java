package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.widget.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\b\"\u0004\b\u0000\u0010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001d\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0016\u0010\"\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010!R\u0016\u0010\t\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0016\u0010&\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010 \u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010("}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPViewPagerIndicator;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "FlutterError", "()V", "", "p0", "ColorUtilsCompanion", "(I)V", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "setViewPager", "(Landroidx/viewpager/widget/ViewPager;)V", "E", "", "list", "setList", "(Ljava/util/List;)V", ContentDisposition.Parameters.Size, "setSize", "(Ljava/lang/Integer;)V", TtmlNode.ATTR_TTS_COLOR, "setColorSelected", "setColorUnSelected", "Landroid/widget/LinearLayout;", "ColorUtils", "ToggleMessageCompanion", "I", "IsEnabledMessageCompanion", "IsEnabledMessage", "Messages_gKt", "Landroidx/viewpager/widget/ViewPager;", "ToggleMessage", "Landroid/content/res/TypedArray;", "Landroid/content/res/TypedArray;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPViewPagerIndicator extends LinearLayout {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TypedArray ToggleMessageCompanion;
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private LinearLayout ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private ViewPager ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPViewPagerIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = 1;
        this.FlutterError = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultContractsStartIntentSenderForResult, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.ToggleMessageCompanion = typedArrayObtainStyledAttributes;
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getInt(R.styleable.ActivityResultContractsTakeVideo, 1);
        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultContractsStartActivityForResultCompanion, getResources().getColor(R.color.WakelockPlusApiCodec));
        this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.ActivityResultContractsStartActivityForResult, getResources().getColor(R.color.ColorUtilsCompanion));
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.WakelockPlusApiCompanioncodec2, (ViewGroup) this, true);
        setOrientation(0);
        setGravity(17);
        this.ColorUtils = (LinearLayout) getChildAt(0).findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi211);
        FlutterError();
        findViewWithTag("ball1").getBackground().setColorFilter(new PorterDuffColorFilter(this.IsEnabledMessage, PorterDuff.Mode.SRC_IN));
    }

    private void FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.removeAllViews();
        int i4 = this.IsEnabledMessageCompanion;
        if (i4 <= 0) {
            return;
        }
        int i5 = 1;
        while (true) {
            View view = new View(getContext());
            view.setId(new Random().nextInt());
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            view.setBackground(ContextExtensionKt.FlutterError(context, R.drawable.IsEnabledMessage));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) getResources().getDimension(R.dimen.ColorUtilsCompanion), (int) getResources().getDimension(R.dimen.ColorUtilsCompanion));
            layoutParams.setMargins((int) getResources().getDimension(R.dimen.ColorUtilsCompanion), 0, (int) getResources().getDimension(R.dimen.ColorUtilsCompanion), 0);
            view.setLayoutParams(layoutParams);
            StringBuilder sb = new StringBuilder("ball");
            sb.append(i5);
            view.setTag(sb.toString());
            view.setId(new Random().nextInt());
            this.ColorUtils.addView(view);
            view.getBackground().setColorFilter(new PorterDuffColorFilter(this.ColorUtilsCompanion, PorterDuff.Mode.SRC_IN));
            if (i5 == i4) {
                return;
            }
            int i6 = ToggleMessage + 63;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
            i5++;
        }
    }

    public final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FlutterError();
        if (p0 <= this.IsEnabledMessageCompanion) {
            StringBuilder sb = new StringBuilder("ball");
            sb.append(p0);
            findViewWithTag(sb.toString()).getBackground().setColorFilter(new PorterDuffColorFilter(this.IsEnabledMessage, PorterDuff.Mode.SRC_IN));
        }
        int i3 = ToggleMessage + 97;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setViewPager(ViewPager viewPager) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewPager, "");
        this.ToggleMessage = viewPager;
        ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: br.com.xpinc.stock.widget.xpviewcomponents.XPViewPagerIndicator.setViewPager.1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 89;
                FlutterError = i3 % 128;
                try {
                    if (i3 % 2 == 0) {
                        Callback.onPageSelected_enter(p0);
                        XPViewPagerIndicator.this.ColorUtilsCompanion(p0);
                    } else {
                        Callback.onPageSelected_enter(p0);
                        XPViewPagerIndicator.this.ColorUtilsCompanion(p0 + 1);
                    }
                } finally {
                    Callback.onPageSelected_exit();
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int p0, float p1, int p2) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 27;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 15 / 0;
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int p0) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        };
        if (viewPager.WakelockPlusApiCompanion == null) {
            viewPager.WakelockPlusApiCompanion = new ArrayList();
        }
        viewPager.WakelockPlusApiCompanion.add(onPageChangeListener);
        ViewPager viewPager2 = this.ToggleMessage;
        if (viewPager2 == null) {
            int i2 = ToggleMessage + 119;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCompanion + 41;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            viewPager2 = null;
        }
        PagerAdapter pagerAdapter = viewPager2.FlutterError;
        Intrinsics.checkNotNull(pagerAdapter);
        setSize(Integer.valueOf(pagerAdapter.ColorUtilsCompanion()));
        FlutterError();
        ColorUtilsCompanion(1);
    }

    public final <E> void setList(List<? extends E> list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        setSize(Integer.valueOf(list.size()));
        FlutterError();
        ColorUtilsCompanion(1);
        int i4 = ToggleMessage + 27;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSize(Integer size) {
        int i = 2 % 2;
        if (size != null) {
            int i2 = WakelockPlusApiCompanion + 51;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            this.IsEnabledMessageCompanion = size.intValue();
            int i4 = WakelockPlusApiCompanion + 85;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setColorSelected(Integer color) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        if (color != null) {
            this.IsEnabledMessage = color.intValue();
            FlutterError();
        }
        int i4 = WakelockPlusApiCompanion + 5;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setColorUnSelected(Integer color) {
        int i = 2 % 2;
        if (color != null) {
            int i2 = ToggleMessage + 5;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                this.ColorUtilsCompanion = color.intValue();
                FlutterError();
                int i3 = 80 / 0;
            } else {
                this.ColorUtilsCompanion = color.intValue();
                FlutterError();
            }
        }
        int i4 = ToggleMessage + 71;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
