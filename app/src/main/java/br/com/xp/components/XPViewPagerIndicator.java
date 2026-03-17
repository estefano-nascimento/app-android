package br.com.xp.components;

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
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.xpviewcomponents.R;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import io.ktor.http.ContentDisposition;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\b\"\u0004\b\u0000\u0010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u001d\u0010\u001aR\u0016\u0010 \u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\u001e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\"R\u0016\u0010\t\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0016\u0010#\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\"R\u0016\u0010$\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010'"}, d2 = {"Lbr/com/xp/components/XPViewPagerIndicator;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "IsEnabledMessageCompanion", "()V", "", "p0", "IsEnabledMessage", "(I)V", "Landroidx/viewpager/widget/ViewPager;", "viewPager", "setViewPager", "(Landroidx/viewpager/widget/ViewPager;)V", "E", "", "list", "setList", "(Ljava/util/List;)V", ContentDisposition.Parameters.Size, "setSize", "(Ljava/lang/Integer;)V", TtmlNode.ATTR_TTS_COLOR, "setColorSelected", "setColorUnSelected", "ColorUtilsCompanion", "Landroid/widget/LinearLayout;", "FlutterError", "ToggleMessageCompanion", "I", "ColorUtils", "WakelockPlusApiCompanion", "Landroidx/viewpager/widget/ViewPager;", "Landroid/content/res/TypedArray;", "Landroid/content/res/TypedArray;", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPViewPagerIndicator extends LinearLayout {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private int ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private LinearLayout FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TypedArray WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtilsCompanion;
    private int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;
    private ViewPager WakelockPlusApiCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPViewPagerIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = 1;
        this.ColorUtils = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.getFlagsValues, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.WakelockPlusApi = typedArrayObtainStyledAttributes;
        this.IsEnabledMessage = typedArrayObtainStyledAttributes.getInt(R.styleable.getFillInIntent, 1);
        this.ColorUtilsCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.getFlagsMask, getResources().getColor(R.color.ICustomTabsService));
        this.IsEnabledMessageCompanion = typedArrayObtainStyledAttributes.getColor(R.styleable.IntentSenderRequestBuilder, getResources().getColor(R.color.IsEnabledMessage));
        typedArrayObtainStyledAttributes.recycle();
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.ToggleMessageCompanion, (ViewGroup) this, true);
        setOrientation(0);
        setGravity(17);
        this.FlutterError = (LinearLayout) getChildAt(0).findViewById(R.id.IEngagementSignalsCallbackStubProxy);
        IsEnabledMessageCompanion();
        findViewWithTag("ball1").getBackground().setColorFilter(new PorterDuffColorFilter(this.ColorUtilsCompanion, PorterDuff.Mode.SRC_IN));
    }

    private void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        this.FlutterError.removeAllViews();
        int i2 = this.IsEnabledMessage;
        if (i2 <= 0) {
            return;
        }
        int i3 = 1;
        while (true) {
            View view = new View(getContext());
            view.setId(new Random().nextInt());
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            view.setBackground(ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.WakelockPlusApi));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) getResources().getDimension(R.dimen.ColorUtils), (int) getResources().getDimension(R.dimen.ColorUtils));
            layoutParams.setMargins((int) getResources().getDimension(R.dimen.ColorUtils), 0, (int) getResources().getDimension(R.dimen.ColorUtils), 0);
            view.setLayoutParams(layoutParams);
            StringBuilder sb = new StringBuilder("ball");
            sb.append(i3);
            view.setTag(sb.toString());
            view.setId(new Random().nextInt());
            this.FlutterError.addView(view);
            view.getBackground().setColorFilter(new PorterDuffColorFilter(this.IsEnabledMessageCompanion, PorterDuff.Mode.SRC_IN));
            if (i3 == i2) {
                return;
            }
            int i4 = WakelockPlusApi;
            int i5 = i4 + 65;
            ToggleMessage = i5 % 128;
            i3 = i5 % 2 != 0 ? i3 + 82 : i3 + 1;
            int i6 = i4 + 77;
            ToggleMessage = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public final void IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        IsEnabledMessageCompanion();
        if (p0 <= this.IsEnabledMessage) {
            StringBuilder sb = new StringBuilder("ball");
            sb.append(p0);
            findViewWithTag(sb.toString()).getBackground().setColorFilter(new PorterDuffColorFilter(this.ColorUtilsCompanion, PorterDuff.Mode.SRC_IN));
            int i3 = WakelockPlusApi + 71;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final void setViewPager(ViewPager viewPager) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewPager, "");
        this.WakelockPlusApiCompanion = viewPager;
        ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: br.com.xp.components.XPViewPagerIndicator.setViewPager.1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Callback.onPageSelected_enter(p0);
                try {
                    XPViewPagerIndicator.this.IsEnabledMessage(p0 + 1);
                    Callback.onPageSelected_exit();
                    int i5 = IsEnabledMessageCompanion + 89;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                } catch (Throwable th) {
                    Callback.onPageSelected_exit();
                    throw th;
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int p0, float p1, int p2) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 67;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        if (viewPager.WakelockPlusApiCompanion == null) {
            viewPager.WakelockPlusApiCompanion = new ArrayList();
            int i2 = ToggleMessage + 23;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
        }
        viewPager.WakelockPlusApiCompanion.add(onPageChangeListener);
        ViewPager viewPager2 = this.WakelockPlusApiCompanion;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApi + 83;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            viewPager2 = null;
        }
        PagerAdapter pagerAdapter = viewPager2.FlutterError;
        Intrinsics.checkNotNull(pagerAdapter);
        setSize(Integer.valueOf(pagerAdapter.ColorUtilsCompanion()));
        IsEnabledMessageCompanion();
        IsEnabledMessage(1);
    }

    public final <E> void setList(List<? extends E> list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
        } else {
            Intrinsics.checkNotNullParameter(list, "");
        }
        setSize(Integer.valueOf(list.size()));
        IsEnabledMessageCompanion();
        IsEnabledMessage(1);
        int i3 = ToggleMessage + 109;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setSize(Integer size) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        if (size != null) {
            int i5 = i3 + 65;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            this.IsEnabledMessage = size.intValue();
        }
        int i7 = WakelockPlusApi + 55;
        ToggleMessage = i7 % 128;
        if (i7 % 2 != 0) {
            throw null;
        }
    }

    public final void setColorSelected(Integer color) {
        int i = 2 % 2;
        if (color != null) {
            int i2 = ToggleMessage + 125;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            this.ColorUtilsCompanion = color.intValue();
            IsEnabledMessageCompanion();
        }
        int i4 = ToggleMessage + 93;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setColorUnSelected(Integer color) {
        int i = 2 % 2;
        if (color != null) {
            int i2 = WakelockPlusApi + 103;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            this.IsEnabledMessageCompanion = color.intValue();
            IsEnabledMessageCompanion();
            int i4 = WakelockPlusApi + 89;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
