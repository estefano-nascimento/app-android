package com.appsamurai.storyly;

import io.ktor.http.ContentDisposition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lcom/appsamurai/storyly/StoryGroupCustomIconSize;", "", "Lcom/appsamurai/storyly/StoryGroupCustomIconType;", "type", "", ContentDisposition.Parameters.Size, "<init>", "(Lcom/appsamurai/storyly/StoryGroupCustomIconType;I)V", "component1", "()Lcom/appsamurai/storyly/StoryGroupCustomIconType;", "component2", "()I", "copy", "(Lcom/appsamurai/storyly/StoryGroupCustomIconType;I)Lcom/appsamurai/storyly/StoryGroupCustomIconSize;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/appsamurai/storyly/StoryGroupCustomIconType;", "getType", "I", "getSize"}, k = 1, mv = {1, 5, 1})
public final /* data */ class StoryGroupCustomIconSize {
    private final int size;
    private final StoryGroupCustomIconType type;

    public StoryGroupCustomIconSize(StoryGroupCustomIconType storyGroupCustomIconType, int i) {
        Intrinsics.checkNotNullParameter(storyGroupCustomIconType, "");
        this.type = storyGroupCustomIconType;
        this.size = i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StoryGroupCustomIconSize(type=");
        sb.append(this.type);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.type.hashCode() * 31) + this.size;
    }

    public final StoryGroupCustomIconType getType() {
        return this.type;
    }

    public final int getSize() {
        return this.size;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoryGroupCustomIconSize)) {
            return false;
        }
        StoryGroupCustomIconSize storyGroupCustomIconSize = (StoryGroupCustomIconSize) other;
        return this.type == storyGroupCustomIconSize.type && this.size == storyGroupCustomIconSize.size;
    }

    public final StoryGroupCustomIconSize copy(StoryGroupCustomIconType type, int size) {
        Intrinsics.checkNotNullParameter(type, "");
        return new StoryGroupCustomIconSize(type, size);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StoryGroupCustomIconType getType() {
        return this.type;
    }

    public static /* synthetic */ StoryGroupCustomIconSize copy$default(StoryGroupCustomIconSize storyGroupCustomIconSize, StoryGroupCustomIconType storyGroupCustomIconType, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            storyGroupCustomIconType = storyGroupCustomIconSize.type;
        }
        if ((i2 & 2) != 0) {
            i = storyGroupCustomIconSize.size;
        }
        return storyGroupCustomIconSize.copy(storyGroupCustomIconType, i);
    }
}
