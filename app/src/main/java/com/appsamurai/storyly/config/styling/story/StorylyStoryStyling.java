package com.appsamurai.storyly.config.styling.story;

import com.appsamurai.storyly.config.styling.story.a;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u000e\u001a\u00020\u00078\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\u00020\u00148\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a"}, d2 = {"Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling;", "Lcom/appsamurai/storyly/config/styling/story/a;", "Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling$Builder;", "builder", "<init>", "(Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling$Builder;)V", "", "", "headerIconBorderColor", "Ljava/util/List;", "getHeaderIconBorderColor$storyly_release", "()Ljava/util/List;", "setHeaderIconBorderColor$storyly_release", "(Ljava/util/List;)V", "titleColor", "I", "getTitleColor$storyly_release", "()I", "setTitleColor$storyly_release", "(I)V", "", "isHeaderIconVisible", "Z", "isHeaderIconVisible$storyly_release", "()Z", "setHeaderIconVisible$storyly_release", "(Z)V", "Builder"}, k = 1, mv = {1, 5, 1})
public final class StorylyStoryStyling extends a {
    private List<Integer> headerIconBorderColor;
    private boolean isHeaderIconVisible;
    private int titleColor;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0001@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0019\u001a\u00020\u00058\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\f8\u0001@\u0001X\u0081\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$"}, d2 = {"Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling$Builder;", "Lcom/appsamurai/storyly/config/styling/story/a$a;", "<init>", "()V", "", "", "colors", "setHeaderIconBorderColor", "(Ljava/util/List;)Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling$Builder;", TtmlNode.ATTR_TTS_COLOR, "setTitleColor", "(I)Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling$Builder;", "", "isVisible", "setHeaderIconVisibility", "(Z)Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling$Builder;", "Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/appsamurai/storyly/config/styling/story/StorylyStoryStyling;", "headerIconBorderColor", "Ljava/util/List;", "getHeaderIconBorderColor$storyly_release", "()Ljava/util/List;", "setHeaderIconBorderColor$storyly_release", "(Ljava/util/List;)V", "titleColor", "I", "getTitleColor$storyly_release", "()I", "setTitleColor$storyly_release", "(I)V", "isHeaderIconVisible", "Z", "isHeaderIconVisible$storyly_release", "()Z", "setHeaderIconVisible$storyly_release", "(Z)V"}, k = 1, mv = {1, 5, 1})
    public static final class Builder extends a.C0144a<Builder> {
        private List<Integer> headerIconBorderColor;
        private boolean isHeaderIconVisible;
        private int titleColor;

        public Builder() {
            com.appsamurai.storyly.config.styling.a aVar = com.appsamurai.storyly.config.styling.a.COLOR_DBDBDB;
            List listListOf = CollectionsKt.listOf((Object[]) new com.appsamurai.storyly.config.styling.a[]{aVar, aVar});
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((com.appsamurai.storyly.config.styling.a) it.next()).a()));
            }
            this.headerIconBorderColor = arrayList;
            this.titleColor = -1;
            this.isHeaderIconVisible = true;
        }

        @Override // com.appsamurai.storyly.config.styling.story.a.C0144a
        public final StorylyStoryStyling build() {
            return new StorylyStoryStyling(this);
        }

        public final void setTitleColor$storyly_release(int i) {
            this.titleColor = i;
        }

        public final Builder setTitleColor(int color) {
            this.titleColor = color;
            return this;
        }

        public final void setHeaderIconVisible$storyly_release(boolean z) {
            this.isHeaderIconVisible = z;
        }

        public final Builder setHeaderIconVisibility(boolean isVisible) {
            this.isHeaderIconVisible = isVisible;
            return this;
        }

        public final void setHeaderIconBorderColor$storyly_release(List<Integer> list) {
            Intrinsics.checkNotNullParameter(list, "");
            this.headerIconBorderColor = list;
        }

        public final Builder setHeaderIconBorderColor(List<Integer> colors) {
            Intrinsics.checkNotNullParameter(colors, "");
            this.headerIconBorderColor = colors;
            return this;
        }

        /* JADX INFO: renamed from: isHeaderIconVisible$storyly_release, reason: from getter */
        public final boolean getIsHeaderIconVisible() {
            return this.isHeaderIconVisible;
        }

        /* JADX INFO: renamed from: getTitleColor$storyly_release, reason: from getter */
        public final int getTitleColor() {
            return this.titleColor;
        }

        public final List<Integer> getHeaderIconBorderColor$storyly_release() {
            return this.headerIconBorderColor;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorylyStoryStyling(Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "");
        this.headerIconBorderColor = builder.getHeaderIconBorderColor$storyly_release();
        this.titleColor = builder.getTitleColor();
        this.isHeaderIconVisible = builder.getIsHeaderIconVisible();
    }

    public final void setTitleColor$storyly_release(int i) {
        this.titleColor = i;
    }

    public final void setHeaderIconVisible$storyly_release(boolean z) {
        this.isHeaderIconVisible = z;
    }

    public final void setHeaderIconBorderColor$storyly_release(List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.headerIconBorderColor = list;
    }

    /* JADX INFO: renamed from: isHeaderIconVisible$storyly_release, reason: from getter */
    public final boolean getIsHeaderIconVisible() {
        return this.isHeaderIconVisible;
    }

    /* JADX INFO: renamed from: getTitleColor$storyly_release, reason: from getter */
    public final int getTitleColor() {
        return this.titleColor;
    }

    public final List<Integer> getHeaderIconBorderColor$storyly_release() {
        return this.headerIconBorderColor;
    }
}
