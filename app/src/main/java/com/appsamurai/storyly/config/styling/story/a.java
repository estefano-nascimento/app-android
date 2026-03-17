package com.appsamurai.storyly.config.styling.story;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private Typeface _interactiveTypeface;
    private Drawable closeButtonIcon;
    private boolean isCloseButtonVisible;
    private boolean isTitleVisible;
    private List<Integer> progressBarColor;
    private Drawable shareButtonIcon;
    private Pair<Integer, Integer> titleTextSize;
    private Typeface titleTypeface;

    public a(C0144a<?> c0144a) {
        Intrinsics.checkNotNullParameter(c0144a, "");
        Typeface titleTypeface$storyly_release = c0144a.getTitleTypeface$storyly_release();
        Intrinsics.checkNotNullExpressionValue(titleTypeface$storyly_release, "");
        this.titleTypeface = titleTypeface$storyly_release;
        this.titleTextSize = c0144a.getTitleTextSize$storyly_release();
        this._interactiveTypeface = c0144a.getInteractiveTypeface$storyly_release();
        this.progressBarColor = c0144a.getProgressBarColor$storyly_release();
        this.isTitleVisible = c0144a.isTitleVisible$storyly_release();
        this.isCloseButtonVisible = c0144a.isCloseButtonVisible$storyly_release();
        this.closeButtonIcon = c0144a.getCloseButtonIcon$storyly_release();
        this.shareButtonIcon = c0144a.getShareButtonIcon$storyly_release();
    }

    public final Typeface getInteractiveTypeface$storyly_release() {
        Typeface typeface = this._interactiveTypeface;
        if (typeface != null) {
            return typeface;
        }
        Typeface typeface2 = Typeface.DEFAULT;
        Intrinsics.checkNotNullExpressionValue(typeface2, "");
        return typeface2;
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.config.styling.story.a$a, reason: collision with other inner class name */
    public static class C0144a<T extends C0144a<T>> {
        private Drawable closeButtonIcon;
        private Typeface interactiveTypeface;
        private boolean isCloseButtonVisible;
        private boolean isTitleVisible;
        private List<Integer> progressBarColor;
        private Drawable shareButtonIcon;
        private Typeface titleTypeface = Typeface.DEFAULT_BOLD;
        private Pair<Integer, Integer> titleTextSize = new Pair<>(1, 14);

        public C0144a() {
            List listListOf = CollectionsKt.listOf((Object[]) new com.appsamurai.storyly.config.styling.a[]{com.appsamurai.storyly.config.styling.a.COLOR_FFFFFF, com.appsamurai.storyly.config.styling.a.COLOR_64FFFFFF});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((com.appsamurai.storyly.config.styling.a) it.next()).a()));
            }
            this.progressBarColor = arrayList;
            this.isTitleVisible = true;
            this.isCloseButtonVisible = true;
        }

        public final void setTitleVisible$storyly_release(boolean z) {
            this.isTitleVisible = z;
        }

        public final T setTitleVisibility(boolean z) {
            this.isTitleVisible = z;
            return this;
        }

        public final void setTitleTypeface$storyly_release(Typeface typeface) {
            this.titleTypeface = typeface;
        }

        public final T setTitleTypeface(Typeface typeface) {
            Intrinsics.checkNotNullParameter(typeface, "");
            this.titleTypeface = typeface;
            return this;
        }

        public final void setTitleTextSize$storyly_release(Pair<Integer, Integer> pair) {
            Intrinsics.checkNotNullParameter(pair, "");
            this.titleTextSize = pair;
        }

        public final T setTitleTextSize(Pair<Integer, Integer> pair) {
            Intrinsics.checkNotNullParameter(pair, "");
            this.titleTextSize = pair;
            return this;
        }

        public final void setShareButtonIcon$storyly_release(Drawable drawable) {
            this.shareButtonIcon = drawable;
        }

        public final T setShareButtonIcon(Drawable drawable) {
            this.shareButtonIcon = drawable;
            return this;
        }

        public final void setProgressBarColor$storyly_release(List<Integer> list) {
            Intrinsics.checkNotNullParameter(list, "");
            this.progressBarColor = list;
        }

        public final T setProgressBarColor(List<Integer> list) {
            Intrinsics.checkNotNullParameter(list, "");
            this.progressBarColor = list;
            return this;
        }

        public final void setInteractiveTypeface$storyly_release(Typeface typeface) {
            this.interactiveTypeface = typeface;
        }

        public final T setInteractiveTypeface(Typeface typeface) {
            this.interactiveTypeface = typeface;
            return this;
        }

        public final void setCloseButtonVisible$storyly_release(boolean z) {
            this.isCloseButtonVisible = z;
        }

        public final T setCloseButtonVisibility(boolean z) {
            this.isCloseButtonVisible = z;
            return this;
        }

        public final void setCloseButtonIcon$storyly_release(Drawable drawable) {
            this.closeButtonIcon = drawable;
        }

        public final T setCloseButtonIcon(Drawable drawable) {
            this.closeButtonIcon = drawable;
            return this;
        }

        public final boolean isTitleVisible$storyly_release() {
            return this.isTitleVisible;
        }

        public final boolean isCloseButtonVisible$storyly_release() {
            return this.isCloseButtonVisible;
        }

        public final Typeface getTitleTypeface$storyly_release() {
            return this.titleTypeface;
        }

        public final Pair<Integer, Integer> getTitleTextSize$storyly_release() {
            return this.titleTextSize;
        }

        public final Drawable getShareButtonIcon$storyly_release() {
            return this.shareButtonIcon;
        }

        public final List<Integer> getProgressBarColor$storyly_release() {
            return this.progressBarColor;
        }

        public final Typeface getInteractiveTypeface$storyly_release() {
            return this.interactiveTypeface;
        }

        public final Drawable getCloseButtonIcon$storyly_release() {
            return this.closeButtonIcon;
        }

        public a build() {
            throw null;
        }
    }

    public final void set_interactiveTypeface$storyly_release(Typeface typeface) {
        this._interactiveTypeface = typeface;
    }

    public final void setTitleVisible$storyly_release(boolean z) {
        this.isTitleVisible = z;
    }

    public final void setTitleTypeface$storyly_release(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "");
        this.titleTypeface = typeface;
    }

    public final void setTitleTextSize$storyly_release(Pair<Integer, Integer> pair) {
        Intrinsics.checkNotNullParameter(pair, "");
        this.titleTextSize = pair;
    }

    public final void setShareButtonIcon$storyly_release(Drawable drawable) {
        this.shareButtonIcon = drawable;
    }

    public final void setProgressBarColor$storyly_release(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.progressBarColor = list;
    }

    public final void setCloseButtonVisible$storyly_release(boolean z) {
        this.isCloseButtonVisible = z;
    }

    public final void setCloseButtonIcon$storyly_release(Drawable drawable) {
        this.closeButtonIcon = drawable;
    }

    public final boolean isTitleVisible$storyly_release() {
        return this.isTitleVisible;
    }

    public final boolean isCloseButtonVisible$storyly_release() {
        return this.isCloseButtonVisible;
    }

    public final Typeface get_interactiveTypeface$storyly_release() {
        return this._interactiveTypeface;
    }

    public final Typeface getTitleTypeface$storyly_release() {
        return this.titleTypeface;
    }

    public final Pair<Integer, Integer> getTitleTextSize$storyly_release() {
        return this.titleTextSize;
    }

    public final Drawable getShareButtonIcon$storyly_release() {
        return this.shareButtonIcon;
    }

    public final List<Integer> getProgressBarColor$storyly_release() {
        return this.progressBarColor;
    }

    public final Drawable getCloseButtonIcon$storyly_release() {
        return this.closeButtonIcon;
    }
}
