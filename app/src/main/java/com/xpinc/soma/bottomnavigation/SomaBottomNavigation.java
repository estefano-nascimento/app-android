package com.xpinc.soma.bottomnavigation;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MenuItem;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.AdkSettings;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.xpinc.soma.analytics.SomaAnalyticsAction;
import com.xpinc.soma.analytics.SomaAnalyticsManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 72\u00020\u0001:\u00017B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u0014R\"\u0010\u0016\u001a\u00020\u00158\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010#\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001e\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R*\u0010&\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R*\u0010)\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010 \"\u0004\b+\u0010\"R*\u0010,\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010\u001e\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R*\u0010/\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u00068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001e\u001a\u0004\b0\u0010 \"\u0004\b1\u0010\"R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u000203028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b4\u00105"}, d2 = {"Lcom/xpinc/soma/bottomnavigation/SomaBottomNavigation;", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "Landroid/content/res/ColorStateList;", "ColorUtils", "(I)Landroid/content/res/ColorStateList;", "Lcom/google/android/material/bottomnavigation/BottomNavigationView$OnNavigationItemSelectedListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setOnNavigationItemSelectedListener", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView$OnNavigationItemSelectedListener;)V", "(II)Landroid/content/res/ColorStateList;", "", "analyticsEnabled", "Z", "getAnalyticsEnabled", "()Z", "setAnalyticsEnabled", "(Z)V", "value", "insetTop", "I", "getInsetTop", "()I", "setInsetTop", "(I)V", "insetBottom", "getInsetBottom", "setInsetBottom", "selectedItemTextColor", "getSelectedItemTextColor", "setSelectedItemTextColor", "unselectedItemTextColor", "getUnselectedItemTextColor", "setUnselectedItemTextColor", "selectedItemIconColor", "getSelectedItemIconColor", "setSelectedItemIconColor", "unselectedItemIconColor", "getUnselectedItemIconColor", "setUnselectedItemIconColor", "", "Lcom/google/android/material/badge/BadgeDrawable;", "IsEnabledMessageCompanion", "Ljava/util/Map;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBottomNavigation extends BottomNavigationView {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Map<Integer, BadgeDrawable> ColorUtilsCompanion;
    private boolean analyticsEnabled;
    private int insetBottom;
    private int insetTop;
    private int selectedItemIconColor;
    private int selectedItemTextColor;
    private int unselectedItemIconColor;
    private int unselectedItemTextColor;

    public /* synthetic */ SomaBottomNavigation(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? R.attr.ColorUtilsCompanion : i, (i3 & 8) != 0 ? R.style.IsEnabledMessage : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SomaBottomNavigation(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.analyticsEnabled = true;
        this.ColorUtilsCompanion = new LinkedHashMap();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.IMediaControllerCallbackDefault, i, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.analyticsEnabled = typedArrayObtainStyledAttributes.getBoolean(R.styleable.IMediaControllerCallbackStubProxy, true);
        setSelectedItemIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStubProxy, 0));
        setUnselectedItemIconColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback_Parcel, 0));
        setSelectedItemTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSessionStub, 0));
        setUnselectedItemTextColor(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaSession, 0));
        setInsetTop(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.IMediaControllerCallbackStub, 0));
        setInsetBottom(typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.RatingCompatStyle, 0));
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(R.styleable.IMediaControllerCallback, 0));
        numValueOf = numValueOf.intValue() == 0 ? null : numValueOf;
        if (numValueOf != null) {
            setBackgroundTintList(ColorUtils(numValueOf.intValue()));
            Unit unit = Unit.INSTANCE;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void setInsetTop(int i) {
        this.insetTop = i;
        setItemPaddingTop(i);
    }

    public final void setInsetBottom(int i) {
        this.insetBottom = i;
        setItemPaddingBottom(i);
    }

    public final void setSelectedItemTextColor(int i) {
        this.selectedItemTextColor = i;
        setItemTextColor(ColorUtils(i, this.unselectedItemTextColor));
    }

    public final void setUnselectedItemTextColor(int i) {
        this.unselectedItemTextColor = i;
        setItemTextColor(ColorUtils(this.selectedItemTextColor, i));
    }

    public final void setSelectedItemIconColor(int i) {
        this.selectedItemIconColor = i;
        setItemIconTintList(ColorUtils(i, this.unselectedItemIconColor));
    }

    public final void setUnselectedItemIconColor(int i) {
        this.unselectedItemIconColor = i;
        setItemIconTintList(ColorUtils(this.selectedItemIconColor, i));
    }

    private static ColorStateList ColorUtils(int i) {
        String string;
        try {
            String hexString = Integer.toHexString(i);
            String hexString2 = Integer.toHexString(MathKt.roundToInt(204.0d));
            if (hexString2.length() == 1) {
                StringBuilder sb = new StringBuilder(AdkSettings.PLATFORM_TYPE_MOBILE);
                sb.append((Object) hexString2);
                hexString2 = sb.toString();
            }
            if (hexString.length() == 6) {
                StringBuilder sb2 = new StringBuilder("#");
                sb2.append((Object) hexString2);
                sb2.append(hexString);
                string = sb2.toString();
            } else {
                Intrinsics.checkNotNull(hexString);
                String strSubstring = hexString.substring(2, hexString.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "");
                StringBuilder sb3 = new StringBuilder("#");
                sb3.append((Object) hexString2);
                sb3.append(strSubstring);
                string = sb3.toString();
            }
            return ColorStateList.valueOf(Color.parseColor(string));
        } catch (Exception unused) {
            return ColorStateList.valueOf(i);
        }
    }

    @Override // com.google.android.material.bottomnavigation.BottomNavigationView
    public final void setOnNavigationItemSelectedListener(final BottomNavigationView.OnNavigationItemSelectedListener onNavigationItemSelectedListener) {
        super.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() { // from class: com.xpinc.soma.bottomnavigation.SomaBottomNavigation$$ExternalSyntheticLambda0
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener
            public final boolean onNavigationItemSelected(MenuItem menuItem) {
                return SomaBottomNavigation.IsEnabledMessage(this.IsEnabledMessage, onNavigationItemSelectedListener, menuItem);
            }
        });
    }

    private static ColorStateList ColorUtils(int p0, int p1) {
        return new ColorStateList(new int[][]{new int[]{-16842912}, new int[]{android.R.attr.state_checked}}, new int[]{p1, p0});
    }

    public static /* synthetic */ boolean IsEnabledMessage(SomaBottomNavigation somaBottomNavigation, BottomNavigationView.OnNavigationItemSelectedListener onNavigationItemSelectedListener, MenuItem menuItem) {
        Intrinsics.checkNotNullParameter(somaBottomNavigation, "");
        Intrinsics.checkNotNullParameter(menuItem, "");
        if (somaBottomNavigation.analyticsEnabled) {
            SomaAnalyticsManager.Companion companion = SomaAnalyticsManager.INSTANCE;
            Context context = somaBottomNavigation.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            SomaAnalyticsManager.Companion.FlutterError(context, "bottom_navigation", TtmlNode.RUBY_BASE, SomaAnalyticsAction.IsEnabledMessageCompanion, String.valueOf(menuItem.getTitle()));
        }
        if (onNavigationItemSelectedListener != null) {
            return onNavigationItemSelectedListener.onNavigationItemSelected(menuItem);
        }
        return false;
    }

    public final void setAnalyticsEnabled(boolean z) {
        this.analyticsEnabled = z;
    }

    public final int getUnselectedItemTextColor() {
        return this.unselectedItemTextColor;
    }

    public final int getUnselectedItemIconColor() {
        return this.unselectedItemIconColor;
    }

    public final int getSelectedItemTextColor() {
        return this.selectedItemTextColor;
    }

    public final int getSelectedItemIconColor() {
        return this.selectedItemIconColor;
    }

    public final int getInsetTop() {
        return this.insetTop;
    }

    public final int getInsetBottom() {
        return this.insetBottom;
    }

    public final boolean getAnalyticsEnabled() {
        return this.analyticsEnabled;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBottomNavigation(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBottomNavigation(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaBottomNavigation(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
