package io.ktor.util.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\" \u0010\u0005\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b\" \u0010\u000b\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u0012\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\b\"\u001a\u0010\u000f\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\n\" \u0010\u0012\u001a\u00020\u00008\u0001X\u0080\u0004¢\u0006\u0012\n\u0004\b\u0012\u0010\u0006\u0012\u0004\b\u0014\u0010\n\u001a\u0004\b\u0013\u0010\b\"\u0014\u0010\u0015\u001a\u00020\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0006\"\u0014\u0010\u0016\u001a\u00020\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0006\"\u001a\u0010\u0017\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\f\n\u0004\b\u0017\u0010\u0010\u0012\u0004\b\u0018\u0010\n\"\u001a\u0010\u0019\u001a\u00020\u000e8\u0000X\u0080T¢\u0006\f\n\u0004\b\u0019\u0010\u0010\u0012\u0004\b\u001a\u0010\n*\n\u0010\u001c\"\u00020\u001b2\u00020\u001b*\u001c\u0010\u001f\u001a\u0004\b\u0000\u0010\u001d\"\b\u0012\u0004\u0012\u00028\u00000\u001e2\b\u0012\u0004\u0012\u00028\u00000\u001e*\f\b\u0002\u0010 \"\u00020\u00012\u00020\u0001*\u001c\u0010\"\u001a\u0004\b\u0000\u0010\u001d\"\b\u0012\u0004\u0012\u00028\u00000!2\b\u0012\u0004\u0012\u00028\u00000!"}, d2 = {"", "Lio/ktor/util/internal/LockFreeLinkedListNode;", "Lio/ktor/util/internal/Node;", "unwrap", "(Ljava/lang/Object;)Lio/ktor/util/internal/LockFreeLinkedListNode;", "ALREADY_REMOVED", "Ljava/lang/Object;", "getALREADY_REMOVED", "()Ljava/lang/Object;", "getALREADY_REMOVED$annotations", "()V", "CONDITION_FALSE", "getCONDITION_FALSE", "getCONDITION_FALSE$annotations", "", "FAILURE", "I", "getFAILURE$annotations", "LIST_EMPTY", "getLIST_EMPTY", "getLIST_EMPTY$annotations", "NO_DECISION", "REMOVE_PREPARED", "SUCCESS", "getSUCCESS$annotations", "UNDECIDED", "getUNDECIDED$annotations", "Lio/ktor/util/internal/LockFreeLinkedListNode$AbstractAtomicDesc;", "AbstractAtomicDesc", "T", "Lio/ktor/util/internal/LockFreeLinkedListNode$AddLastDesc;", "AddLastDesc", "Node", "Lio/ktor/util/internal/LockFreeLinkedListNode$RemoveFirstDesc;", "RemoveFirstDesc"}, k = 2, mv = {1, 4, 1})
public final class LockFreeLinkedListKt {
    public static final int FAILURE = 2;
    public static final int SUCCESS = 1;
    public static final int UNDECIDED = 0;
    private static final Object CONDITION_FALSE = new Symbol("CONDITION_FALSE");
    private static final Object ALREADY_REMOVED = new Symbol("ALREADY_REMOVED");
    private static final Object LIST_EMPTY = new Symbol("LIST_EMPTY");
    private static final Object REMOVE_PREPARED = new Symbol("REMOVE_PREPARED");
    private static final Object NO_DECISION = new Symbol("NO_DECISION");

    public static /* synthetic */ void getALREADY_REMOVED$annotations() {
    }

    public static /* synthetic */ void getCONDITION_FALSE$annotations() {
    }

    public static /* synthetic */ void getFAILURE$annotations() {
    }

    public static /* synthetic */ void getLIST_EMPTY$annotations() {
    }

    public static /* synthetic */ void getSUCCESS$annotations() {
    }

    public static /* synthetic */ void getUNDECIDED$annotations() {
    }

    public static final LockFreeLinkedListNode unwrap(Object obj) {
        LockFreeLinkedListNode lockFreeLinkedListNode;
        Intrinsics.checkNotNullParameter(obj, "");
        Removed removed = (Removed) (!(obj instanceof Removed) ? null : obj);
        return (removed == null || (lockFreeLinkedListNode = removed.ref) == null) ? (LockFreeLinkedListNode) obj : lockFreeLinkedListNode;
    }

    public static final Object getLIST_EMPTY() {
        return LIST_EMPTY;
    }

    public static final Object getCONDITION_FALSE() {
        return CONDITION_FALSE;
    }

    public static final Object getALREADY_REMOVED() {
        return ALREADY_REMOVED;
    }
}
