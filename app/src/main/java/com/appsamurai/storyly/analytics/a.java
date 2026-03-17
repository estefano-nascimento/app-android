package com.appsamurai.storyly.analytics;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static final a A;
    public static final a B;
    public static final a C;
    public static final a D;
    public static final a E;
    public static final a F;
    public static final a G;
    public static final a H;
    public static final a I;
    public static final a J;
    public static final a K;
    public static final a L;
    public static final a M;
    public static final a N;
    public static final a O;
    public static final a P;
    public static final a Q;
    public static final a R;
    public static final a S;
    public static final a T;
    public static final a U;
    public static final a V;
    public static final a W;
    public static final a X;
    public static final a Y;
    public static final a Z;
    public static final a a0;
    public static final a b;
    public static final a b0;
    public static final a c;
    public static final a c0;
    public static final a d;
    public static final a d0;
    public static final a e;
    public static final /* synthetic */ a[] e0;
    public static final a f;
    public static final a g;
    public static final a h;
    public static final a i;
    public static final a j;
    public static final a k;
    public static final a l;
    public static final a m;
    public static final a n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f33o;
    public static final a p;
    public static final a q;
    public static final a r;
    public static final a s;
    public static final a t;
    public static final a u;
    public static final a v;
    public static final a w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final a f34x;
    public static final a y;
    public static final a z;
    public final List<StorylyEvent> a;

    static {
        StorylyEvent storylyEvent = StorylyEvent.StoryGroupOpened;
        a aVar = new a("Selected", 0, CollectionsKt.listOf((Object[]) new StorylyEvent[]{storylyEvent, StorylyEvent.StoryGroupUserOpened}));
        b = aVar;
        a aVar2 = new a("DeepLinkOpened", 1, CollectionsKt.listOf((Object[]) new StorylyEvent[]{storylyEvent, StorylyEvent.StoryGroupDeepLinkOpened}));
        c = aVar2;
        a aVar3 = new a("ProgrammaticallySelected", 2, CollectionsKt.listOf((Object[]) new StorylyEvent[]{storylyEvent, StorylyEvent.StoryGroupProgrammaticallyOpened}));
        d = aVar3;
        a aVar4 = new a("GroupComplete", 3, CollectionsKt.listOf(StorylyEvent.StoryGroupCompleted));
        e = aVar4;
        a aVar5 = new a("LastGroupCompleted", 4, null);
        f = aVar5;
        a aVar6 = new a("PreviousSwiped", 5, CollectionsKt.listOf(StorylyEvent.StoryGroupPreviousSwiped));
        g = aVar6;
        a aVar7 = new a("NextSwiped", 6, CollectionsKt.listOf(StorylyEvent.StoryGroupNextSwiped));
        h = aVar7;
        StorylyEvent storylyEvent2 = StorylyEvent.StoryGroupClosed;
        a aVar8 = new a("Dismissed", 7, CollectionsKt.listOf(storylyEvent2));
        i = aVar8;
        a aVar9 = new a("Closed", 8, CollectionsKt.listOf(storylyEvent2));
        j = aVar9;
        a aVar10 = new a("Impression", 9, CollectionsKt.listOf(StorylyEvent.StoryImpression));
        k = aVar10;
        a aVar11 = new a("Viewed", 10, CollectionsKt.listOf(StorylyEvent.StoryViewed));
        l = aVar11;
        a aVar12 = new a("Complete", 11, CollectionsKt.listOf(StorylyEvent.StoryCompleted));
        m = aVar12;
        a aVar13 = new a("PreviousClicked", 12, CollectionsKt.listOf(StorylyEvent.StoryPreviousClicked));
        n = aVar13;
        a aVar14 = new a("NextClicked", 13, CollectionsKt.listOf(StorylyEvent.StoryNextClicked));
        f33o = aVar14;
        a aVar15 = new a("Paused", 14, CollectionsKt.listOf(StorylyEvent.StoryPaused));
        p = aVar15;
        a aVar16 = new a("Resumed", 15, CollectionsKt.listOf(StorylyEvent.StoryResumed));
        q = aVar16;
        a aVar17 = new a("LinkShared", 16, CollectionsKt.listOf(StorylyEvent.StoryShared));
        r = aVar17;
        a aVar18 = new a("Liked", 17, CollectionsKt.listOf(StorylyEvent.StoryLiked));
        s = aVar18;
        a aVar19 = new a("ActionClicked", 18, CollectionsKt.listOf(StorylyEvent.StoryCTAClicked));
        t = aVar19;
        a aVar20 = new a("ReactionClicked", 19, CollectionsKt.listOf(StorylyEvent.StoryEmojiClicked));
        u = aVar20;
        a aVar21 = new a("PollSelected", 20, CollectionsKt.listOf(StorylyEvent.StoryPollAnswered));
        v = aVar21;
        a aVar22 = new a("QuizAnswered", 21, CollectionsKt.listOf(StorylyEvent.StoryQuizAnswered));
        w = aVar22;
        a aVar23 = new a("ImageQuizAnswered", 22, CollectionsKt.listOf(StorylyEvent.StoryImageQuizAnswered));
        f34x = aVar23;
        a aVar24 = new a("CountdownReminderAdded", 23, CollectionsKt.listOf(StorylyEvent.StoryCountdownReminderAdded));
        y = aVar24;
        a aVar25 = new a("CountdownReminderRemoved", 24, CollectionsKt.listOf(StorylyEvent.StoryCountdownReminderRemoved));
        z = aVar25;
        a aVar26 = new a("Rated", 25, CollectionsKt.listOf(StorylyEvent.StoryRated));
        A = aVar26;
        a aVar27 = new a("ProductTagExpanded", 26, CollectionsKt.listOf(StorylyEvent.StoryProductTagExpanded));
        B = aVar27;
        a aVar28 = new a("ButtonActionClicked", 27, CollectionsKt.listOf(StorylyEvent.StoryButtonActionClicked));
        C = aVar28;
        a aVar29 = new a("ImageButtonActionClicked", 28, CollectionsKt.listOf(StorylyEvent.StoryImageButtonActionClicked));
        D = aVar29;
        a aVar30 = new a("SwipeActionClicked", 29, CollectionsKt.listOf(StorylyEvent.StorySwipeActionClicked));
        E = aVar30;
        a aVar31 = new a("ProductTagClicked", 30, CollectionsKt.listOf(StorylyEvent.StoryProductTagClicked));
        F = aVar31;
        a aVar32 = new a("ProductCardClicked", 31, CollectionsKt.listOf(StorylyEvent.StoryProductCardClicked));
        G = aVar32;
        a aVar33 = new a("ProductCatalogClicked", 32, CollectionsKt.listOf(StorylyEvent.StoryProductCatalogClicked));
        H = aVar33;
        a aVar34 = new a("PromoCodeCopied", 33, CollectionsKt.listOf(StorylyEvent.StoryPromoCodeCopied));
        I = aVar34;
        a aVar35 = new a("CommentSent", 34, CollectionsKt.listOf(StorylyEvent.StoryCommentSent));
        J = aVar35;
        a aVar36 = new a("CommentInputFocus", 35, CollectionsKt.listOf(StorylyEvent.StoryCommentInputOpened));
        K = aVar36;
        a aVar37 = new a("CommentInputFocusClear", 36, CollectionsKt.listOf(StorylyEvent.StoryCommentInputClosed));
        L = aVar37;
        a aVar38 = new a("Seeked", 37, CollectionsKt.listOf(StorylyEvent.StorySeeked));
        M = aVar38;
        a aVar39 = new a("OnScreen", 38, null);
        N = aVar39;
        a aVar40 = new a("LoadCompleted", 39, null);
        O = aVar40;
        a aVar41 = new a("ParseFailed", 40, null);
        P = aVar41;
        a aVar42 = new a("BarViewed", 41, CollectionsKt.listOf(StorylyEvent.StorylyBarImpression));
        Q = aVar42;
        a aVar43 = new a("ProductCartAdded", 42, CollectionsKt.listOf(StorylyEvent.StoryProductCartAdded));
        R = aVar43;
        a aVar44 = new a("ProductCartAddFailed", 43, CollectionsKt.listOf(StorylyEvent.StoryProductCartAddFailed));
        S = aVar44;
        a aVar45 = new a("ProductSheetOpened", 44, CollectionsKt.listOf(StorylyEvent.StoryProductSheetOpened));
        T = aVar45;
        a aVar46 = new a("ProductAdded", 45, CollectionsKt.listOf(StorylyEvent.StoryProductAdded));
        U = aVar46;
        a aVar47 = new a("ProductUpdated", 46, CollectionsKt.listOf(StorylyEvent.StoryProductUpdated));
        V = aVar47;
        a aVar48 = new a("ProductRemoved", 47, CollectionsKt.listOf(StorylyEvent.StoryProductRemoved));
        W = aVar48;
        a aVar49 = new a("CheckoutButtonClicked", 48, CollectionsKt.listOf(StorylyEvent.StoryCheckoutButtonClicked));
        X = aVar49;
        a aVar50 = new a("CartButtonClicked", 49, CollectionsKt.listOf(StorylyEvent.StoryCartButtonClicked));
        Y = aVar50;
        a aVar51 = new a("CartViewClicked", 50, CollectionsKt.listOf(StorylyEvent.StoryCartViewClicked));
        Z = aVar51;
        a aVar52 = new a("ProductSelected", 51, CollectionsKt.listOf(StorylyEvent.StoryProductSelected));
        a0 = aVar52;
        a aVar53 = new a("WishlistRemoved", 52, CollectionsKt.listOf(StorylyEvent.StoryWishlistRemoved));
        b0 = aVar53;
        a aVar54 = new a("WishlistFailed", 53, CollectionsKt.listOf(StorylyEvent.StoryWishlistFailed));
        c0 = aVar54;
        a aVar55 = new a("WishlistAdded", 54, CollectionsKt.listOf(StorylyEvent.StoryWishlistAdded));
        d0 = aVar55;
        e0 = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15, aVar16, aVar17, aVar18, aVar19, aVar20, aVar21, aVar22, aVar23, aVar24, aVar25, aVar26, aVar27, aVar28, aVar29, aVar30, aVar31, aVar32, aVar33, aVar34, aVar35, aVar36, aVar37, aVar38, aVar39, aVar40, aVar41, aVar42, aVar43, aVar44, aVar45, aVar46, aVar47, aVar48, aVar49, aVar50, aVar51, aVar52, aVar53, aVar54, aVar55};
    }

    public a(String str, int i2, List list) {
        this.a = list;
    }

    public static a[] values() {
        return (a[]) e0.clone();
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }
}
