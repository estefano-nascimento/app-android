package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class ScrollEventAdapter extends RecyclerView.OnScrollListener {
    private final ViewPager2 ArtificialStackFrames;
    ViewPager2.OnPageChangeCallback ColorUtils;
    boolean ColorUtilsCompanion;
    boolean FlutterError;
    ScrollEventValues IsEnabledMessage;
    public int IsEnabledMessageCompanion;
    private int Messages_gKt;
    private final LinearLayoutManager ToggleMessage;
    private final RecyclerView ToggleMessageCompanion;
    private int WakelockPlusApi;
    private boolean WakelockPlusApiCompanion;
    private int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private boolean WakelockPlusApiCompanioncodec2;

    ScrollEventAdapter(ViewPager2 viewPager2) {
        this.ArtificialStackFrames = viewPager2;
        RecyclerView recyclerView = viewPager2.WakelockPlusApi;
        this.ToggleMessageCompanion = recyclerView;
        this.ToggleMessage = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.IsEnabledMessage = new ScrollEventValues();
        FlutterError();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        int i2 = this.WakelockPlusApi;
        if (!(i2 == 1 && this.IsEnabledMessageCompanion == 1) && i == 1) {
            this.ColorUtilsCompanion = false;
            this.WakelockPlusApi = 1;
            int i3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (i3 != -1) {
                this.Messages_gKt = i3;
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
            } else if (this.Messages_gKt == -1) {
                this.Messages_gKt = this.ToggleMessage.findFirstVisibleItemPosition();
            }
            IsEnabledMessage(1);
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 2) {
            if (this.WakelockPlusApiCompanioncodec2) {
                IsEnabledMessage(2);
                this.WakelockPlusApiCompanion = true;
                return;
            }
            return;
        }
        if ((i2 == 1 || i2 == 4) && i == 0) {
            IsEnabledMessageCompanion();
            if (!this.WakelockPlusApiCompanioncodec2) {
                if (this.IsEnabledMessage.IsEnabledMessageCompanion != -1) {
                    int i4 = this.IsEnabledMessage.IsEnabledMessageCompanion;
                    ViewPager2.OnPageChangeCallback onPageChangeCallback = this.ColorUtils;
                    if (onPageChangeCallback != null) {
                        onPageChangeCallback.onPageScrolled(i4, 0.0f, 0);
                    }
                }
            } else if (this.IsEnabledMessage.ColorUtilsCompanion == 0) {
                if (this.Messages_gKt != this.IsEnabledMessage.IsEnabledMessageCompanion) {
                    int i5 = this.IsEnabledMessage.IsEnabledMessageCompanion;
                    ViewPager2.OnPageChangeCallback onPageChangeCallback2 = this.ColorUtils;
                    if (onPageChangeCallback2 != null) {
                        onPageChangeCallback2.onPageSelected(i5);
                    }
                }
            }
            IsEnabledMessage(0);
            FlutterError();
        }
        if (this.WakelockPlusApi == 2 && i == 0 && this.FlutterError) {
            IsEnabledMessageCompanion();
            if (this.IsEnabledMessage.ColorUtilsCompanion == 0) {
                if (this.WakelockPlusApiCompanionExternalSyntheticLambda1 != this.IsEnabledMessage.IsEnabledMessageCompanion) {
                    int i6 = this.IsEnabledMessage.IsEnabledMessageCompanion == -1 ? 0 : this.IsEnabledMessage.IsEnabledMessageCompanion;
                    ViewPager2.OnPageChangeCallback onPageChangeCallback3 = this.ColorUtils;
                    if (onPageChangeCallback3 != null) {
                        onPageChangeCallback3.onPageSelected(i6);
                    }
                }
                IsEnabledMessage(0);
                FlutterError();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0026  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onScrolled(androidx.recyclerview.widget.RecyclerView r5, int r6, int r7) {
        /*
            r4 = this;
            r5 = 1
            r4.WakelockPlusApiCompanioncodec2 = r5
            r4.IsEnabledMessageCompanion()
            boolean r0 = r4.WakelockPlusApiCompanion
            r1 = -1
            r2 = 0
            if (r0 == 0) goto L44
            r4.WakelockPlusApiCompanion = r2
            if (r7 > 0) goto L26
            if (r7 != 0) goto L32
            if (r6 >= 0) goto L16
            r6 = r5
            goto L17
        L16:
            r6 = r2
        L17:
            androidx.viewpager2.widget.ViewPager2 r7 = r4.ArtificialStackFrames
            androidx.recyclerview.widget.LinearLayoutManager r7 = r7.WakelockPlusApiCompanion
            int r7 = r7.getLayoutDirection()
            if (r7 == r5) goto L23
            r7 = r2
            goto L24
        L23:
            r7 = r5
        L24:
            if (r6 != r7) goto L32
        L26:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r6 = r4.IsEnabledMessage
            int r6 = r6.ColorUtilsCompanion
            if (r6 == 0) goto L32
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r6 = r4.IsEnabledMessage
            int r6 = r6.IsEnabledMessageCompanion
            int r6 = r6 + r5
            goto L36
        L32:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r6 = r4.IsEnabledMessage
            int r6 = r6.IsEnabledMessageCompanion
        L36:
            r4.WakelockPlusApiCompanionExternalSyntheticLambda1 = r6
            int r7 = r4.Messages_gKt
            if (r7 == r6) goto L56
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r7 = r4.ColorUtils
            if (r7 == 0) goto L56
            r7.onPageSelected(r6)
            goto L56
        L44:
            int r6 = r4.WakelockPlusApi
            if (r6 != 0) goto L56
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r6 = r4.IsEnabledMessage
            int r6 = r6.IsEnabledMessageCompanion
            if (r6 != r1) goto L4f
            r6 = r2
        L4f:
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r7 = r4.ColorUtils
            if (r7 == 0) goto L56
            r7.onPageSelected(r6)
        L56:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r6 = r4.IsEnabledMessage
            int r6 = r6.IsEnabledMessageCompanion
            if (r6 != r1) goto L5e
            r6 = r2
            goto L62
        L5e:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r6 = r4.IsEnabledMessage
            int r6 = r6.IsEnabledMessageCompanion
        L62:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r7 = r4.IsEnabledMessage
            float r7 = r7.IsEnabledMessage
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r0 = r4.IsEnabledMessage
            int r0 = r0.ColorUtilsCompanion
            androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback r3 = r4.ColorUtils
            if (r3 == 0) goto L71
            r3.onPageScrolled(r6, r7, r0)
        L71:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r6 = r4.IsEnabledMessage
            int r6 = r6.IsEnabledMessageCompanion
            int r7 = r4.WakelockPlusApiCompanionExternalSyntheticLambda1
            if (r6 == r7) goto L7b
            if (r7 != r1) goto L8b
        L7b:
            androidx.viewpager2.widget.ScrollEventAdapter$ScrollEventValues r6 = r4.IsEnabledMessage
            int r6 = r6.ColorUtilsCompanion
            if (r6 != 0) goto L8b
            int r6 = r4.IsEnabledMessageCompanion
            if (r6 == r5) goto L8b
            r4.IsEnabledMessage(r2)
            r4.FlutterError()
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager2.widget.ScrollEventAdapter.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
    }

    final void IsEnabledMessageCompanion() {
        int top;
        boolean z;
        int top2;
        int i;
        int bottom;
        int i2;
        ScrollEventValues scrollEventValues = this.IsEnabledMessage;
        scrollEventValues.IsEnabledMessageCompanion = this.ToggleMessage.findFirstVisibleItemPosition();
        if (scrollEventValues.IsEnabledMessageCompanion != -1) {
            View viewFindViewByPosition = this.ToggleMessage.findViewByPosition(scrollEventValues.IsEnabledMessageCompanion);
            if (viewFindViewByPosition != null) {
                int leftDecorationWidth = this.ToggleMessage.getLeftDecorationWidth(viewFindViewByPosition);
                int rightDecorationWidth = this.ToggleMessage.getRightDecorationWidth(viewFindViewByPosition);
                int topDecorationHeight = this.ToggleMessage.getTopDecorationHeight(viewFindViewByPosition);
                int bottomDecorationHeight = this.ToggleMessage.getBottomDecorationHeight(viewFindViewByPosition);
                ViewGroup.LayoutParams layoutParams = viewFindViewByPosition.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    leftDecorationWidth += marginLayoutParams.leftMargin;
                    rightDecorationWidth += marginLayoutParams.rightMargin;
                    topDecorationHeight += marginLayoutParams.topMargin;
                    bottomDecorationHeight += marginLayoutParams.bottomMargin;
                }
                int height = viewFindViewByPosition.getHeight() + topDecorationHeight + bottomDecorationHeight;
                int width = viewFindViewByPosition.getWidth();
                if (this.ToggleMessage.getOrientation() == 0) {
                    top = (viewFindViewByPosition.getLeft() - leftDecorationWidth) - this.ToggleMessageCompanion.getPaddingLeft();
                    if (this.ArtificialStackFrames.WakelockPlusApiCompanion.getLayoutDirection() == 1) {
                        top = -top;
                    }
                    height = width + leftDecorationWidth + rightDecorationWidth;
                } else {
                    top = (viewFindViewByPosition.getTop() - topDecorationHeight) - this.ToggleMessageCompanion.getPaddingTop();
                }
                scrollEventValues.ColorUtilsCompanion = -top;
                if (scrollEventValues.ColorUtilsCompanion < 0) {
                    AnimateLayoutChangeDetector animateLayoutChangeDetector = new AnimateLayoutChangeDetector(this.ToggleMessage);
                    int childCount = animateLayoutChangeDetector.ColorUtilsCompanion.getChildCount();
                    if (childCount != 0) {
                        boolean z2 = animateLayoutChangeDetector.ColorUtilsCompanion.getOrientation() == 0;
                        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, childCount, 2);
                        for (int i3 = 0; i3 < childCount; i3++) {
                            View childAt = animateLayoutChangeDetector.ColorUtilsCompanion.getChildAt(i3);
                            if (childAt == null) {
                                throw new IllegalStateException("null view contained in the view hierarchy");
                            }
                            ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : AnimateLayoutChangeDetector.IsEnabledMessage;
                            int[] iArr2 = iArr[i3];
                            if (z2) {
                                top2 = childAt.getLeft();
                                i = marginLayoutParams2.leftMargin;
                            } else {
                                top2 = childAt.getTop();
                                i = marginLayoutParams2.topMargin;
                            }
                            iArr2[0] = top2 - i;
                            int[] iArr3 = iArr[i3];
                            if (z2) {
                                bottom = childAt.getRight();
                                i2 = marginLayoutParams2.rightMargin;
                            } else {
                                bottom = childAt.getBottom();
                                i2 = marginLayoutParams2.bottomMargin;
                            }
                            iArr3[1] = bottom + i2;
                        }
                        Arrays.sort(iArr, new Comparator<int[]>() { // from class: androidx.viewpager2.widget.AnimateLayoutChangeDetector.1
                            AnonymousClass1() {
                            }

                            @Override // java.util.Comparator
                            public /* bridge */ /* synthetic */ int compare(int[] iArr4, int[] iArr5) {
                                return iArr4[0] - iArr5[0];
                            }
                        });
                        int i4 = 1;
                        while (true) {
                            if (i4 < childCount) {
                                if (iArr[i4 - 1][1] != iArr[i4][0]) {
                                    break;
                                } else {
                                    i4++;
                                }
                            } else {
                                int[] iArr4 = iArr[0];
                                int i5 = iArr4[1];
                                int i6 = iArr4[0];
                                if (i6 > 0 || iArr[childCount - 1][1] < i5 - i6) {
                                    break;
                                }
                            }
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z || animateLayoutChangeDetector.ColorUtilsCompanion.getChildCount() <= 1) {
                        int childCount2 = animateLayoutChangeDetector.ColorUtilsCompanion.getChildCount();
                        for (int i7 = 0; i7 < childCount2; i7++) {
                            if (AnimateLayoutChangeDetector.ColorUtilsCompanion(animateLayoutChangeDetector.ColorUtilsCompanion.getChildAt(i7))) {
                                throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
                            }
                        }
                    }
                    throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(scrollEventValues.ColorUtilsCompanion)));
                }
                scrollEventValues.IsEnabledMessage = height != 0 ? scrollEventValues.ColorUtilsCompanion / height : 0.0f;
                return;
            }
            scrollEventValues.IsEnabledMessageCompanion = -1;
            scrollEventValues.IsEnabledMessage = 0.0f;
            scrollEventValues.ColorUtilsCompanion = 0;
            return;
        }
        scrollEventValues.IsEnabledMessageCompanion = -1;
        scrollEventValues.IsEnabledMessage = 0.0f;
        scrollEventValues.ColorUtilsCompanion = 0;
    }

    final void IsEnabledMessage(int i, boolean z) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback;
        this.WakelockPlusApi = z ? 2 : 3;
        this.ColorUtilsCompanion = false;
        boolean z2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1 != i;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = i;
        IsEnabledMessage(2);
        if (!z2 || (onPageChangeCallback = this.ColorUtils) == null) {
            return;
        }
        onPageChangeCallback.onPageSelected(i);
    }

    private void IsEnabledMessage(int i) {
        if ((this.WakelockPlusApi == 3 && this.IsEnabledMessageCompanion == 0) || this.IsEnabledMessageCompanion == i) {
            return;
        }
        this.IsEnabledMessageCompanion = i;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.ColorUtils;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.onPageScrollStateChanged(i);
        }
    }

    static final class ScrollEventValues {
        int ColorUtilsCompanion;
        float IsEnabledMessage;
        int IsEnabledMessageCompanion;

        ScrollEventValues() {
        }
    }

    private void FlutterError() {
        this.WakelockPlusApi = 0;
        this.IsEnabledMessageCompanion = 0;
        ScrollEventValues scrollEventValues = this.IsEnabledMessage;
        scrollEventValues.IsEnabledMessageCompanion = -1;
        scrollEventValues.IsEnabledMessage = 0.0f;
        scrollEventValues.ColorUtilsCompanion = 0;
        this.Messages_gKt = -1;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1;
        this.WakelockPlusApiCompanion = false;
        this.WakelockPlusApiCompanioncodec2 = false;
        this.ColorUtilsCompanion = false;
        this.FlutterError = false;
    }
}
