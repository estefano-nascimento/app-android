package com.appsamurai.storyly.verticalfeed.reelslist;

import android.view.View;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.verticalfeed.reelslist.ReelsListRecyclerView;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class h extends Lambda implements Function1<View, String> {
    public final /* synthetic */ ReelsListRecyclerView.b a;

    @Override // kotlin.jvm.functions.Function1
    public final String invoke(View view) {
        View view2 = view;
        Intrinsics.checkNotNullParameter(view2, "");
        n nVar = view2 instanceof n ? (n) view2 : null;
        i0 storylyGroupItem = nVar == null ? null : nVar.getStorylyGroupItem();
        if (storylyGroupItem == null) {
            return "";
        }
        Iterator<i0> it = this.a.a().iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            i0 next = it.next();
            if (Intrinsics.areEqual(storylyGroupItem.a, next == null ? null : next.a)) {
                break;
            }
            i++;
        }
        ReelsListRecyclerView.b bVar = this.a;
        return bVar.b.d.a(storylyGroupItem.h ? R.string.st_desc_story_group_pinned : R.string.st_desc_story_group_unpinned, Integer.valueOf(i + 1), Integer.valueOf(bVar.getItemCount()), storylyGroupItem.b, bVar.b.d.a(storylyGroupItem.u ? R.string.st_desc_seen : R.string.st_desc_unseen, (2 & 2) != 0 ? new Object[0] : null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ReelsListRecyclerView.b bVar) {
        super(1);
        this.a = bVar;
    }
}
