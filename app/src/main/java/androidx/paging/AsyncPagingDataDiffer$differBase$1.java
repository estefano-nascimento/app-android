package androidx.paging;

import kotlin.Metadata;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004JO\u0010\u000f\u001a\u0004\u0018\u00010\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/AsyncPagingDataDiffer$differBase$1;", "Landroidx/paging/PagingDataDiffer;", "", "ColorUtils", "()Z", "Landroidx/paging/NullPaddedList;", "p0", "p1", "Landroidx/paging/CombinedLoadStates;", "p2", "", "p3", "Lkotlin/Function0;", "", "p4", "ColorUtilsCompanion", "(Landroidx/paging/NullPaddedList;Landroidx/paging/NullPaddedList;Landroidx/paging/CombinedLoadStates;ILkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {1, 4, 2})
public final class AsyncPagingDataDiffer$differBase$1<T> extends PagingDataDiffer<T> {
    final /* synthetic */ AsyncPagingDataDiffer ColorUtils;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.paging.PagingDataDiffer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(androidx.paging.NullPaddedList<T> r5, androidx.paging.NullPaddedList<T> r6, androidx.paging.CombinedLoadStates r7, int r8, kotlin.jvm.functions.Function0<kotlin.Unit> r9, kotlin.coroutines.Continuation<? super java.lang.Integer> r10) {
        /*
            r4 = this;
            boolean r7 = r10 instanceof androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1
            if (r7 == 0) goto L14
            r7 = r10
            androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1 r7 = (androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1) r7
            int r0 = r7.ToggleMessage
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r10 = r7.ToggleMessage
            int r10 = r10 + r1
            r7.ToggleMessage = r10
            goto L19
        L14:
            androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1 r7 = new androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$1
            r7.<init>(r4, r10)
        L19:
            java.lang.Object r10 = r7.Messages_gKt
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.ToggleMessage
            r2 = 1
            if (r1 == 0) goto L46
            if (r1 != r2) goto L3e
            int r8 = r7.IsEnabledMessageCompanion
            java.lang.Object r5 = r7.IsEnabledMessage
            r9 = r5
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            java.lang.Object r5 = r7.FlutterError
            r6 = r5
            androidx.paging.NullPaddedList r6 = (androidx.paging.NullPaddedList) r6
            java.lang.Object r5 = r7.ColorUtilsCompanion
            androidx.paging.NullPaddedList r5 = (androidx.paging.NullPaddedList) r5
            java.lang.Object r7 = r7.ColorUtils
            androidx.paging.AsyncPagingDataDiffer$differBase$1 r7 = (androidx.paging.AsyncPagingDataDiffer$differBase$1) r7
            kotlin.ResultKt.throwOnFailure(r10)
            goto L9c
        L3e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L46:
            kotlin.ResultKt.throwOnFailure(r10)
            int r10 = r5.IsEnabledMessageCompanion()
            r1 = 0
            r3 = 0
            if (r10 != 0) goto L62
            r9.invoke()
            androidx.paging.AsyncPagingDataDiffer r5 = r4.ColorUtils
            androidx.paging.DifferCallback r5 = r5.getColorUtilsCompanion()
            int r6 = r6.IsEnabledMessageCompanion()
            r5.FlutterError(r1, r6)
            goto Lb2
        L62:
            int r10 = r6.IsEnabledMessageCompanion()
            if (r10 != 0) goto L79
            r9.invoke()
            androidx.paging.AsyncPagingDataDiffer r6 = r4.ColorUtils
            androidx.paging.DifferCallback r6 = r6.getColorUtilsCompanion()
            int r5 = r5.IsEnabledMessageCompanion()
            r6.IsEnabledMessageCompanion(r1, r5)
            goto Lb2
        L79:
            androidx.paging.AsyncPagingDataDiffer r10 = r4.ColorUtils
            kotlinx.coroutines.CoroutineDispatcher r10 = androidx.paging.AsyncPagingDataDiffer.ColorUtils(r10)
            kotlin.coroutines.CoroutineContext r10 = (kotlin.coroutines.CoroutineContext) r10
            androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1 r1 = new androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1
            r1.<init>(r4, r5, r6, r3)
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r7.ColorUtils = r4
            r7.ColorUtilsCompanion = r5
            r7.FlutterError = r6
            r7.IsEnabledMessage = r9
            r7.IsEnabledMessageCompanion = r8
            r7.ToggleMessage = r2
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.IsEnabledMessageCompanion(r10, r1, r7)
            if (r10 != r0) goto L9b
            return r0
        L9b:
            r7 = r4
        L9c:
            androidx.paging.NullPaddedDiffResult r10 = (androidx.paging.NullPaddedDiffResult) r10
            r9.invoke()
            androidx.paging.AsyncPagingDataDiffer r7 = r7.ColorUtils
            androidx.recyclerview.widget.ListUpdateCallback r7 = androidx.paging.AsyncPagingDataDiffer.FlutterError(r7)
            androidx.paging.NullPaddedListDiffHelperKt.ColorUtils(r5, r7, r6, r10)
            int r5 = androidx.paging.NullPaddedListDiffHelperKt.ColorUtils(r5, r10, r6, r8)
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r5)
        Lb2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.AsyncPagingDataDiffer$differBase$1.ColorUtilsCompanion(androidx.paging.NullPaddedList, androidx.paging.NullPaddedList, androidx.paging.CombinedLoadStates, int, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.paging.PagingDataDiffer
    public final boolean ColorUtils() {
        return this.ColorUtils.FlutterError;
    }
}
