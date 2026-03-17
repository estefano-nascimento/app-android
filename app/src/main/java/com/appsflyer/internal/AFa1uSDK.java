package com.appsflyer.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AFa1uSDK {
    public static final byte[] $$a = null;
    public static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static byte[] AFLogger$LogLevel;
    private static Object AFVersionDeclaration;
    private static int AppsFlyer2dXConversionCallback;
    private static Object afErrorLogForExcManagerOnly;
    private static byte[] afLogForce;
    public static final Map<Integer, Object> afVerboseLog;
    private static final Map<String, Object> getLevel;
    private static byte[] init;
    private static int onAppOpenAttributionNative;
    private static long onInstallConversionDataLoadedNative;

    /* JADX WARN: Can't wrap try/catch for region: R(14:(1:132)(1:(1:135)(13:(1:137)(1:138)|974|139|140|966|141|(2:(4:144|(2:146|(3:148|1037|149)(1:150))(1:151)|152|1132)(2:153|1131)|154)|1130|155|(3:157|911|158)(1:(3:167|1002|168)(10:(3:177|1094|178)(12:186|955|187|188|897|189|190|1066|191|192|1128|193)|238|224|242|120|121|844|(1:(2:846|(2:1119|848)(1:849))(2:1118|850))|851|(2:853|1115)(6:1114|855|856|1017|857|858)))|159|1129|193))|133|974|139|140|966|141|(0)|1130|155|(0)(0)|159|1129|193) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x035c, code lost:
    
        if (((java.lang.Boolean) java.lang.Class.forName($$c(r24[r14], 809, r24[r13])).getMethod($$c((byte) (-com.appsflyer.internal.AFa1uSDK.$$a[311(0x137, float:4.36E-43)]), 736, r24[790(0x316, float:1.107E-42)]), null).invoke(r12, null)).booleanValue() != false) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x0777, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0778, code lost:
    
        r33 = r5;
        r30 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x077e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x077f, code lost:
    
        r31 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1114:0x1953 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1118:0x192d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:497:0x109f A[Catch: all -> 0x10b9, TryCatch #86 {all -> 0x10b9, blocks: (B:488:0x108d, B:495:0x1098, B:497:0x109f, B:498:0x10a0, B:507:0x10b1, B:509:0x10b7, B:510:0x10b8, B:410:0x0f1a, B:414:0x0f46, B:416:0x0f4a, B:418:0x0f51, B:419:0x0f52, B:422:0x0f58, B:424:0x0f5f, B:425:0x0f60, B:427:0x0f62, B:429:0x0f69, B:430:0x0f6a, B:413:0x0f29, B:409:0x0eed, B:407:0x0eb6), top: B:916:0x0f29, inners: #19, #28, #34 }] */
    /* JADX WARN: Removed duplicated region for block: B:498:0x10a0 A[Catch: all -> 0x10b9, TryCatch #86 {all -> 0x10b9, blocks: (B:488:0x108d, B:495:0x1098, B:497:0x109f, B:498:0x10a0, B:507:0x10b1, B:509:0x10b7, B:510:0x10b8, B:410:0x0f1a, B:414:0x0f46, B:416:0x0f4a, B:418:0x0f51, B:419:0x0f52, B:422:0x0f58, B:424:0x0f5f, B:425:0x0f60, B:427:0x0f62, B:429:0x0f69, B:430:0x0f6a, B:413:0x0f29, B:409:0x0eed, B:407:0x0eb6), top: B:916:0x0f29, inners: #19, #28, #34 }] */
    /* JADX WARN: Removed duplicated region for block: B:509:0x10b7 A[Catch: all -> 0x10b9, TryCatch #86 {all -> 0x10b9, blocks: (B:488:0x108d, B:495:0x1098, B:497:0x109f, B:498:0x10a0, B:507:0x10b1, B:509:0x10b7, B:510:0x10b8, B:410:0x0f1a, B:414:0x0f46, B:416:0x0f4a, B:418:0x0f51, B:419:0x0f52, B:422:0x0f58, B:424:0x0f5f, B:425:0x0f60, B:427:0x0f62, B:429:0x0f69, B:430:0x0f6a, B:413:0x0f29, B:409:0x0eed, B:407:0x0eb6), top: B:916:0x0f29, inners: #19, #28, #34 }] */
    /* JADX WARN: Removed duplicated region for block: B:510:0x10b8 A[Catch: all -> 0x10b9, TRY_LEAVE, TryCatch #86 {all -> 0x10b9, blocks: (B:488:0x108d, B:495:0x1098, B:497:0x109f, B:498:0x10a0, B:507:0x10b1, B:509:0x10b7, B:510:0x10b8, B:410:0x0f1a, B:414:0x0f46, B:416:0x0f4a, B:418:0x0f51, B:419:0x0f52, B:422:0x0f58, B:424:0x0f5f, B:425:0x0f60, B:427:0x0f62, B:429:0x0f69, B:430:0x0f6a, B:413:0x0f29, B:409:0x0eed, B:407:0x0eb6), top: B:916:0x0f29, inners: #19, #28, #34 }] */
    /* JADX WARN: Removed duplicated region for block: B:787:0x184c A[Catch: all -> 0x18f9, TryCatch #111 {all -> 0x18f9, blocks: (B:662:0x165e, B:667:0x167c, B:669:0x1682, B:670:0x1683, B:672:0x1685, B:674:0x168e, B:675:0x168f, B:677:0x1691, B:679:0x169a, B:680:0x169b, B:685:0x16a5, B:689:0x16d6, B:694:0x16ed, B:696:0x16f6, B:697:0x16f7, B:702:0x1703, B:708:0x1776, B:710:0x177c, B:711:0x177d, B:713:0x177f, B:715:0x178b, B:716:0x178c, B:725:0x179f, B:727:0x17a5, B:728:0x17a6, B:730:0x17a8, B:732:0x17b4, B:733:0x17b5, B:741:0x17c9, B:743:0x17cf, B:744:0x17d0, B:746:0x17d2, B:748:0x17df, B:749:0x17e0, B:757:0x17f4, B:759:0x17fa, B:760:0x17fb, B:764:0x1806, B:766:0x1815, B:767:0x1816, B:785:0x1846, B:787:0x184c, B:788:0x184d, B:800:0x186e, B:802:0x1874, B:803:0x1875, B:814:0x18a0, B:816:0x18a7, B:817:0x18a8, B:824:0x18c5, B:826:0x18cb, B:827:0x18cc, B:829:0x18ce, B:831:0x18e1, B:832:0x18e2, B:834:0x18e4, B:836:0x18f7, B:837:0x18f8, B:704:0x173c, B:705:0x1773, B:600:0x1355, B:657:0x15f3, B:655:0x15b6, B:575:0x123f, B:249:0x082d, B:533:0x112d, B:247:0x07eb, B:324:0x0b4b), top: B:1089:0x165e, inners: #42, #49, #52, #57, #78, #92, #93, #102, #115 }] */
    /* JADX WARN: Removed duplicated region for block: B:788:0x184d A[Catch: all -> 0x18f9, TryCatch #111 {all -> 0x18f9, blocks: (B:662:0x165e, B:667:0x167c, B:669:0x1682, B:670:0x1683, B:672:0x1685, B:674:0x168e, B:675:0x168f, B:677:0x1691, B:679:0x169a, B:680:0x169b, B:685:0x16a5, B:689:0x16d6, B:694:0x16ed, B:696:0x16f6, B:697:0x16f7, B:702:0x1703, B:708:0x1776, B:710:0x177c, B:711:0x177d, B:713:0x177f, B:715:0x178b, B:716:0x178c, B:725:0x179f, B:727:0x17a5, B:728:0x17a6, B:730:0x17a8, B:732:0x17b4, B:733:0x17b5, B:741:0x17c9, B:743:0x17cf, B:744:0x17d0, B:746:0x17d2, B:748:0x17df, B:749:0x17e0, B:757:0x17f4, B:759:0x17fa, B:760:0x17fb, B:764:0x1806, B:766:0x1815, B:767:0x1816, B:785:0x1846, B:787:0x184c, B:788:0x184d, B:800:0x186e, B:802:0x1874, B:803:0x1875, B:814:0x18a0, B:816:0x18a7, B:817:0x18a8, B:824:0x18c5, B:826:0x18cb, B:827:0x18cc, B:829:0x18ce, B:831:0x18e1, B:832:0x18e2, B:834:0x18e4, B:836:0x18f7, B:837:0x18f8, B:704:0x173c, B:705:0x1773, B:600:0x1355, B:657:0x15f3, B:655:0x15b6, B:575:0x123f, B:249:0x082d, B:533:0x112d, B:247:0x07eb, B:324:0x0b4b), top: B:1089:0x165e, inners: #42, #49, #52, #57, #78, #92, #93, #102, #115 }] */
    /* JADX WARN: Removed duplicated region for block: B:802:0x1874 A[Catch: all -> 0x18f9, TryCatch #111 {all -> 0x18f9, blocks: (B:662:0x165e, B:667:0x167c, B:669:0x1682, B:670:0x1683, B:672:0x1685, B:674:0x168e, B:675:0x168f, B:677:0x1691, B:679:0x169a, B:680:0x169b, B:685:0x16a5, B:689:0x16d6, B:694:0x16ed, B:696:0x16f6, B:697:0x16f7, B:702:0x1703, B:708:0x1776, B:710:0x177c, B:711:0x177d, B:713:0x177f, B:715:0x178b, B:716:0x178c, B:725:0x179f, B:727:0x17a5, B:728:0x17a6, B:730:0x17a8, B:732:0x17b4, B:733:0x17b5, B:741:0x17c9, B:743:0x17cf, B:744:0x17d0, B:746:0x17d2, B:748:0x17df, B:749:0x17e0, B:757:0x17f4, B:759:0x17fa, B:760:0x17fb, B:764:0x1806, B:766:0x1815, B:767:0x1816, B:785:0x1846, B:787:0x184c, B:788:0x184d, B:800:0x186e, B:802:0x1874, B:803:0x1875, B:814:0x18a0, B:816:0x18a7, B:817:0x18a8, B:824:0x18c5, B:826:0x18cb, B:827:0x18cc, B:829:0x18ce, B:831:0x18e1, B:832:0x18e2, B:834:0x18e4, B:836:0x18f7, B:837:0x18f8, B:704:0x173c, B:705:0x1773, B:600:0x1355, B:657:0x15f3, B:655:0x15b6, B:575:0x123f, B:249:0x082d, B:533:0x112d, B:247:0x07eb, B:324:0x0b4b), top: B:1089:0x165e, inners: #42, #49, #52, #57, #78, #92, #93, #102, #115 }] */
    /* JADX WARN: Removed duplicated region for block: B:803:0x1875 A[Catch: all -> 0x18f9, TryCatch #111 {all -> 0x18f9, blocks: (B:662:0x165e, B:667:0x167c, B:669:0x1682, B:670:0x1683, B:672:0x1685, B:674:0x168e, B:675:0x168f, B:677:0x1691, B:679:0x169a, B:680:0x169b, B:685:0x16a5, B:689:0x16d6, B:694:0x16ed, B:696:0x16f6, B:697:0x16f7, B:702:0x1703, B:708:0x1776, B:710:0x177c, B:711:0x177d, B:713:0x177f, B:715:0x178b, B:716:0x178c, B:725:0x179f, B:727:0x17a5, B:728:0x17a6, B:730:0x17a8, B:732:0x17b4, B:733:0x17b5, B:741:0x17c9, B:743:0x17cf, B:744:0x17d0, B:746:0x17d2, B:748:0x17df, B:749:0x17e0, B:757:0x17f4, B:759:0x17fa, B:760:0x17fb, B:764:0x1806, B:766:0x1815, B:767:0x1816, B:785:0x1846, B:787:0x184c, B:788:0x184d, B:800:0x186e, B:802:0x1874, B:803:0x1875, B:814:0x18a0, B:816:0x18a7, B:817:0x18a8, B:824:0x18c5, B:826:0x18cb, B:827:0x18cc, B:829:0x18ce, B:831:0x18e1, B:832:0x18e2, B:834:0x18e4, B:836:0x18f7, B:837:0x18f8, B:704:0x173c, B:705:0x1773, B:600:0x1355, B:657:0x15f3, B:655:0x15b6, B:575:0x123f, B:249:0x082d, B:533:0x112d, B:247:0x07eb, B:324:0x0b4b), top: B:1089:0x165e, inners: #42, #49, #52, #57, #78, #92, #93, #102, #115 }] */
    /* JADX WARN: Removed duplicated region for block: B:816:0x18a7 A[Catch: all -> 0x18f9, TryCatch #111 {all -> 0x18f9, blocks: (B:662:0x165e, B:667:0x167c, B:669:0x1682, B:670:0x1683, B:672:0x1685, B:674:0x168e, B:675:0x168f, B:677:0x1691, B:679:0x169a, B:680:0x169b, B:685:0x16a5, B:689:0x16d6, B:694:0x16ed, B:696:0x16f6, B:697:0x16f7, B:702:0x1703, B:708:0x1776, B:710:0x177c, B:711:0x177d, B:713:0x177f, B:715:0x178b, B:716:0x178c, B:725:0x179f, B:727:0x17a5, B:728:0x17a6, B:730:0x17a8, B:732:0x17b4, B:733:0x17b5, B:741:0x17c9, B:743:0x17cf, B:744:0x17d0, B:746:0x17d2, B:748:0x17df, B:749:0x17e0, B:757:0x17f4, B:759:0x17fa, B:760:0x17fb, B:764:0x1806, B:766:0x1815, B:767:0x1816, B:785:0x1846, B:787:0x184c, B:788:0x184d, B:800:0x186e, B:802:0x1874, B:803:0x1875, B:814:0x18a0, B:816:0x18a7, B:817:0x18a8, B:824:0x18c5, B:826:0x18cb, B:827:0x18cc, B:829:0x18ce, B:831:0x18e1, B:832:0x18e2, B:834:0x18e4, B:836:0x18f7, B:837:0x18f8, B:704:0x173c, B:705:0x1773, B:600:0x1355, B:657:0x15f3, B:655:0x15b6, B:575:0x123f, B:249:0x082d, B:533:0x112d, B:247:0x07eb, B:324:0x0b4b), top: B:1089:0x165e, inners: #42, #49, #52, #57, #78, #92, #93, #102, #115 }] */
    /* JADX WARN: Removed duplicated region for block: B:817:0x18a8 A[Catch: all -> 0x18f9, TryCatch #111 {all -> 0x18f9, blocks: (B:662:0x165e, B:667:0x167c, B:669:0x1682, B:670:0x1683, B:672:0x1685, B:674:0x168e, B:675:0x168f, B:677:0x1691, B:679:0x169a, B:680:0x169b, B:685:0x16a5, B:689:0x16d6, B:694:0x16ed, B:696:0x16f6, B:697:0x16f7, B:702:0x1703, B:708:0x1776, B:710:0x177c, B:711:0x177d, B:713:0x177f, B:715:0x178b, B:716:0x178c, B:725:0x179f, B:727:0x17a5, B:728:0x17a6, B:730:0x17a8, B:732:0x17b4, B:733:0x17b5, B:741:0x17c9, B:743:0x17cf, B:744:0x17d0, B:746:0x17d2, B:748:0x17df, B:749:0x17e0, B:757:0x17f4, B:759:0x17fa, B:760:0x17fb, B:764:0x1806, B:766:0x1815, B:767:0x1816, B:785:0x1846, B:787:0x184c, B:788:0x184d, B:800:0x186e, B:802:0x1874, B:803:0x1875, B:814:0x18a0, B:816:0x18a7, B:817:0x18a8, B:824:0x18c5, B:826:0x18cb, B:827:0x18cc, B:829:0x18ce, B:831:0x18e1, B:832:0x18e2, B:834:0x18e4, B:836:0x18f7, B:837:0x18f8, B:704:0x173c, B:705:0x1773, B:600:0x1355, B:657:0x15f3, B:655:0x15b6, B:575:0x123f, B:249:0x082d, B:533:0x112d, B:247:0x07eb, B:324:0x0b4b), top: B:1089:0x165e, inners: #42, #49, #52, #57, #78, #92, #93, #102, #115 }] */
    /* JADX WARN: Removed duplicated region for block: B:846:0x1922 A[Catch: Exception -> 0x19b3, TRY_ENTER, TryCatch #41 {Exception -> 0x19b3, blocks: (B:3:0x002b, B:5:0x0043, B:33:0x012e, B:867:0x19aa, B:869:0x19b1, B:870:0x19b2, B:37:0x017a, B:43:0x01e5, B:45:0x01eb, B:46:0x01ec, B:48:0x01ee, B:50:0x01f5, B:51:0x01f6, B:56:0x0208, B:61:0x0257, B:63:0x025d, B:64:0x025e, B:65:0x025f, B:67:0x029c, B:78:0x02e4, B:82:0x02ed, B:86:0x02f6, B:93:0x0302, B:854:0x1939, B:846:0x1922, B:851:0x1930, B:853:0x1934, B:855:0x1953, B:861:0x19a0, B:863:0x19a6, B:864:0x19a7, B:849:0x192a, B:57:0x0222, B:857:0x1966, B:858:0x199d, B:35:0x0158, B:39:0x01c2, B:38:0x018a), top: B:957:0x002b, inners: #26, #72, #80, #103, #107 }] */
    /* JADX WARN: Removed duplicated region for block: B:853:0x1934 A[Catch: Exception -> 0x19b3, TryCatch #41 {Exception -> 0x19b3, blocks: (B:3:0x002b, B:5:0x0043, B:33:0x012e, B:867:0x19aa, B:869:0x19b1, B:870:0x19b2, B:37:0x017a, B:43:0x01e5, B:45:0x01eb, B:46:0x01ec, B:48:0x01ee, B:50:0x01f5, B:51:0x01f6, B:56:0x0208, B:61:0x0257, B:63:0x025d, B:64:0x025e, B:65:0x025f, B:67:0x029c, B:78:0x02e4, B:82:0x02ed, B:86:0x02f6, B:93:0x0302, B:854:0x1939, B:846:0x1922, B:851:0x1930, B:853:0x1934, B:855:0x1953, B:861:0x19a0, B:863:0x19a6, B:864:0x19a7, B:849:0x192a, B:57:0x0222, B:857:0x1966, B:858:0x199d, B:35:0x0158, B:39:0x01c2, B:38:0x018a), top: B:957:0x002b, inners: #26, #72, #80, #103, #107 }] */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v15 */
    /* JADX WARN: Type inference failed for: r28v16 */
    /* JADX WARN: Type inference failed for: r28v17 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v22 */
    /* JADX WARN: Type inference failed for: r28v26 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v38 */
    /* JADX WARN: Type inference failed for: r28v39 */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v40 */
    /* JADX WARN: Type inference failed for: r28v41 */
    /* JADX WARN: Type inference failed for: r28v42 */
    /* JADX WARN: Type inference failed for: r28v46 */
    /* JADX WARN: Type inference failed for: r28v47 */
    /* JADX WARN: Type inference failed for: r28v48 */
    /* JADX WARN: Type inference failed for: r28v49 */
    /* JADX WARN: Type inference failed for: r28v50 */
    /* JADX WARN: Type inference failed for: r28v58 */
    /* JADX WARN: Type inference failed for: r28v59 */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v64 */
    /* JADX WARN: Type inference failed for: r28v65 */
    /* JADX WARN: Type inference failed for: r28v66 */
    /* JADX WARN: Type inference failed for: r28v67 */
    /* JADX WARN: Type inference failed for: r28v68 */
    /* JADX WARN: Type inference failed for: r28v69 */
    /* JADX WARN: Type inference failed for: r28v70 */
    /* JADX WARN: Type inference failed for: r28v71 */
    /* JADX WARN: Type inference failed for: r28v72 */
    /* JADX WARN: Type inference failed for: r28v73 */
    /* JADX WARN: Type inference failed for: r28v74 */
    /* JADX WARN: Type inference failed for: r28v75 */
    /* JADX WARN: Type inference failed for: r28v76 */
    /* JADX WARN: Type inference failed for: r28v77 */
    /* JADX WARN: Type inference failed for: r28v78 */
    /* JADX WARN: Type inference failed for: r28v79 */
    /* JADX WARN: Type inference failed for: r4v78, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r4v93, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v113 */
    /* JADX WARN: Type inference failed for: r6v143 */
    /* JADX WARN: Type inference failed for: r6v217 */
    /* JADX WARN: Type inference failed for: r6v218 */
    /* JADX WARN: Type inference failed for: r6v284 */
    /* JADX WARN: Type inference failed for: r6v285 */
    /* JADX WARN: Type inference failed for: r6v286 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v115 */
    /* JADX WARN: Type inference failed for: r8v116 */
    /* JADX WARN: Type inference failed for: r8v117 */
    /* JADX WARN: Type inference failed for: r8v118 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v122 */
    /* JADX WARN: Type inference failed for: r8v131 */
    /* JADX WARN: Type inference failed for: r8v132 */
    /* JADX WARN: Type inference failed for: r8v133 */
    /* JADX WARN: Type inference failed for: r8v134 */
    /* JADX WARN: Type inference failed for: r8v135 */
    /* JADX WARN: Type inference failed for: r8v149 */
    /* JADX WARN: Type inference failed for: r8v151 */
    /* JADX WARN: Type inference failed for: r8v152 */
    /* JADX WARN: Type inference failed for: r8v153 */
    /* JADX WARN: Type inference failed for: r8v155 */
    /* JADX WARN: Type inference failed for: r8v156 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v42, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v45, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v52, types: [int, short] */
    /* JADX WARN: Type inference failed for: r8v53 */
    /* JADX WARN: Type inference failed for: r8v54, types: [int] */
    /* JADX WARN: Type inference failed for: r8v61 */
    /* JADX WARN: Type inference failed for: r8v80 */
    /* JADX WARN: Type inference failed for: r8v82, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v83 */
    /* JADX WARN: Type inference failed for: r8v84 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r8v94 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    static {
        /*
            Method dump skipped, instruction units count: 6628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1uSDK.<clinit>():void");
    }

    private AFa1uSDK() {
    }

    public static Object valueOf(char c, int i, int i2) throws Throwable {
        int i3 = $11 + 63;
        int i4 = i3 % 128;
        $10 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        Object obj = afErrorLogForExcManagerOnly;
        $11 = (i4 + 5) % 128;
        try {
            return Class.forName($$c((byte) (-$$a[311]), 566, r7[46]), true, (ClassLoader) AFVersionDeclaration).getMethod($$c(r7[362], 278, r7[308]), Character.TYPE, Integer.TYPE, Integer.TYPE).invoke(obj, Character.valueOf(c), Integer.valueOf(i), Integer.valueOf(i2));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    static void init$0() {
        int i = $11;
        $10 = ((i ^ 35) + ((i & 35) << 1)) % 128;
        byte[] bArr = new byte[972];
        System.arraycopy("s<Ås\të\u00153ÅúAìÍ\u000f\u0000\u0001ó\r\u0001\u001bÛþû\u0001!ß\u0002\r\u0004ô\të\u00153Â\u000bó\u00079ÛÚ\u0006ÿ\u000føî\u0003\u0000\r÷ú3Ñ\u0000\u0004\u0003\u0006\u0002í\u000bú\u0001\të\u00153À\u0005úAìÉ\u0005\u000f#Í\u000f\u0000\u0001óó\nò\u0003\u0006\u00056¿üEìÍ\fý\b@Î\u0011óÿ\nú\u0001\të\u00153ÅúAìÉ\u0005\u000f$Ï\u0000\u0011è0Ûþû\u0001!ß\u0002\r\u0004ô\u0003õö\rþ=»ú\u0006ÿ\u000fø?åÛ!èøþýù5ßí5×\u000bî\u0000'Ý\u000eýÿó\r\u0004ý\u001eÑ\t\u0000ó\u0002ñ.Ýý\u0007ò/Û÷û\nÿí)é\u0005\tõ\u000f\u0002ñ1âþû\u0003!Û÷\r\u0004ý\u0003õö\rþ=»ú\u0006ÿ\u000fø?êßí2Ýý\u0007ô\u000bÿ\u0006ü\u0002þû\u0003\u0003õö\rþ=»ú\u0006ÿ\u000fø?ìáî\u000e!ßí5×\u000bî\u0000'Ý\u000eýÿó\u0002ñ1Ô\u000bÿ\"âþû\u0003!Û÷ú\u000b\u000bûýÛ-Ñ\u0000+Ï\u0011÷ú Û\t\u000bô\u0002>Îñ\u0000ý\rúó\u0014óCÆûú\u000fó\u0004\rõ=îûå0·'\u000fù'\u0000\u0015ù\u0017øºÿOº\u0005õ\u0000\n\u0001þøøS´\u0007ÿòK\u0015ú\u0016ø\u0015ü\u0014ø\u0015ø\u0018øûýÛ-Ñ\u0000+Ï\u0011÷ú$ïï\u0011ô\bñ\u000fó$íô\b\të\u00153Â\u000bó\u00079ë×\u000bî\u0000'Ý\u000eýÿóó\nò\u0003\u0006\u00056Íñ\u0000BíÑ\u0000)Ûý\r\u0001õù\u000eñ\"í\u0004ý\u0015á\u0002óÌô\u0002>Îñ\u0000ý\rúó\u0014óCÆûú\u000fó\u0004\rõ=Í5\të\u00153ÅúAêãí\u0013\u0018Ûþû\u0001!ß\u0002\r\u0004ôý\u000eý ßí\të\u00153ÅúAìÉ\u0005\u000f$Ï\u0000\u0011è*Ú\u0001\u0004û\u0001!ß\u0002\r\u0004ô\b\u0002ù\u0002ñ1×\u000bî\u0000'Ý\u000eýÿóË\u0003í\u00132Ë\u0003í\u00132ÿù\u0007ñ\u000f\u0002ñ.\u0002\u000fùì\u0016ûú\u0002ñ1âñý&Þ\u000bÿô\u0002?Íñ\u0000ý\rúó\u0014óDÅûú\u000fó\u0004\rõ>íûå0·'\u000fù'\u0000\rí\u000bó\u0011\u0019ã\u0007ð\u0011ïù)ïí\f#Ù\u0007ø\b÷ú\u0001÷ýü\u000eÌô\u0002>Îñ\u0000ý\rúó\u0014óCÆûú\u000fó\u0004\rõ=Î4\të\u00153ÅúAº\u0007ý\fû÷\u0002ñ$Þ\u0003ÿ\u000bóþû\u0002ñ3ßï\u0004\u0003÷\u0001\u000f\u0015ïí\fó\nò\u0003\u0006\u00056Íñ\u0000BíÞï\u000bó\rõû%ìö\r\u0004ý\të\u00153ÅúAèÝý\u0007\u0016Ú\u0001\u0004û\u0001!ß\u0002\r\u0004ô\u0002ó\u0017å\tõ\u000f\të\u00153ÅúAåú\nÍ\u0015þõü\u000bú\u0001ó\nò\u0003\u0006\u00056º\u000fí\u0004FÚïí\u0004\u001fá\u000býù\u000fí\f\u001cãöÿ\u0002ñ+Û\u0005õ\u000b\bõ+Ñ\u0000\u0004\u0003\u0006\u0002í\u000bú\u0001\të\u00153ÅúAèÝý\u0007\u0015ý\u0013øî\u0003\u0000\r÷ú ëü\b\u0018äý\u0000\u0003ö\të\u00153ÅúAèÝý\u0007!ßò\u0010ñ\tùü\u0005ý\u0005-É\u0005\u000f$Ï\u0000\u0011èý\u000eý!×\u000bî\u0000ô\u0002?Íñ\u0000ý\rúó\u0014ó\u0005\u0011ñô\u0002>Îñ\u0000ý\rúó\u0014óCÆûú\u000fó\u0004\rõ=îûå0¼\"\u000fù'\u00ad\rí\u000bó\u0011\u0019ã\u0007ð\u0011ïù5Û÷\r\u0002ï\u0005ý\t\u0004ò\të\u00153ÅúAåÛþû\u0001!ß\u0002\r\u0004ô".getBytes("ISO-8859-1"), 0, bArr, 0, 972);
        $$a = bArr;
        $$b = 197;
        int i2 = $10;
        int i3 = (i2 & 33) + (i2 | 33);
        $11 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public static int AFKeystoreWrapper(Object obj) throws Throwable {
        int i = $11;
        int i2 = ((i | 59) << 1) - (i ^ 59);
        int i3 = i2 % 128;
        $10 = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Object obj2 = afErrorLogForExcManagerOnly;
        $11 = (((i3 | 91) << 1) - (i3 ^ 91)) % 128;
        $11 = (i3 + 85) % 128;
        try {
            return ((Integer) Class.forName($$c((byte) (-$$a[311]), 566, r7[46]), true, (ClassLoader) AFVersionDeclaration).getMethod($$c(r7[362], 359, r7[35]), Object.class).invoke(obj2, obj)).intValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int AFInAppEventParameterName(int i) throws Throwable {
        int i2 = $10;
        int i3 = ((i2 ^ 39) + ((i2 & 39) << 1)) % 128;
        $11 = i3;
        Object obj = afErrorLogForExcManagerOnly;
        $10 = (((i3 | 25) << 1) - (i3 ^ 25)) % 128;
        $10 = (i3 + 15) % 128;
        try {
            int iIntValue = ((Integer) Class.forName($$c((byte) (-$$a[311]), 566, r7[46]), true, (ClassLoader) AFVersionDeclaration).getMethod($$c(r7[362], 278, r7[308]), Integer.TYPE).invoke(obj, Integer.valueOf(i))).intValue();
            $11 = ($10 + 29) % 128;
            return iIntValue;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x005d A[PHI: r1 r4 r5 r8 r9 r10
      0x005d: PHI (r1v19 int) = (r1v11 int), (r1v23 int) binds: [B:8:0x005b, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x005d: PHI (r4v2 byte[]) = (r4v0 byte[]), (r4v3 byte[]) binds: [B:8:0x005b, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x005d: PHI (r5v11 int) = (r5v3 int), (r5v17 int) binds: [B:8:0x005b, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x005d: PHI (r8v11 int) = (r8v1 int), (r8v21 int) binds: [B:8:0x005b, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x005d: PHI (r9v7 byte[]) = (r9v2 byte[]), (r9v12 byte[]) binds: [B:8:0x005b, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x005d: PHI (r10v12 int) = (r10v7 int), (r10v15 int) binds: [B:8:0x005b, B:5:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r8, int r9, short r10) {
        /*
            int r0 = com.appsflyer.internal.AFa1uSDK.$11
            r1 = r0 | 73
            r2 = 1
            int r1 = r1 << r2
            r0 = r0 ^ 73
            int r1 = r1 - r0
            int r0 = r1 % 128
            com.appsflyer.internal.AFa1uSDK.$10 = r0
            int r1 = r1 % 2
            r3 = 0
            if (r1 == 0) goto L36
            r1 = 59
            int r10 = r1 >>> r10
            r1 = r9 & 114(0x72, float:1.6E-43)
            r9 = r9 | 114(0x72, float:1.6E-43)
            int r1 = r1 + r9
            int r1 = r1 + (-27)
            r9 = r8 ^ (-9)
            r8 = r8 & (-9)
            int r8 = r8 << r2
            int r9 = r9 + r8
            r8 = r9 | 19
            int r8 = r8 << r2
            r9 = r9 ^ 19
            int r8 = r8 - r9
            byte[] r9 = com.appsflyer.internal.AFa1uSDK.$$a
            byte[] r4 = new byte[r10]
            r5 = r10 & 21
            r10 = r10 | 21
            int r5 = r5 + r10
            r10 = r2
            if (r9 != 0) goto L72
            goto L5d
        L36:
            int r10 = -r10
            r1 = r10 & 36
            r10 = r10 | 36
            int r1 = r1 + r10
            r10 = r9 | (-36)
            int r10 = r10 << r2
            r9 = r9 ^ (-36)
            int r10 = r10 - r9
            int r8 = r8 + 41
            byte[] r9 = com.appsflyer.internal.AFa1uSDK.$$a
            byte[] r4 = new byte[r1]
            r5 = r1 ^ (-87)
            r1 = r1 & (-87)
            int r1 = r1 << r2
            int r5 = r5 + r1
            r1 = r5 | 86
            int r1 = r1 << r2
            r5 = r5 ^ 86
            int r5 = r1 - r5
            r1 = r10 & 40
            r10 = r10 | 40
            int r1 = r1 + r10
            r10 = r3
            if (r9 != 0) goto L72
        L5d:
            r6 = r0 | 117(0x75, float:1.64E-43)
            int r6 = r6 << r2
            r0 = r0 ^ 117(0x75, float:1.64E-43)
            int r6 = r6 - r0
            int r6 = r6 % 128
            com.appsflyer.internal.AFa1uSDK.$11 = r6
            r0 = r6 & 21
            r6 = r6 | 21
            int r0 = r0 + r6
            int r0 = r0 % 128
            com.appsflyer.internal.AFa1uSDK.$10 = r0
            r0 = r5
            goto L9d
        L72:
            byte r0 = (byte) r8
            r4[r10] = r0
            if (r10 != r5) goto L85
            java.lang.String r8 = new java.lang.String
            r8.<init>(r4, r3)
            int r9 = com.appsflyer.internal.AFa1uSDK.$11
            int r9 = r9 + 43
            int r9 = r9 % 128
            com.appsflyer.internal.AFa1uSDK.$10 = r9
            return r8
        L85:
            r0 = r10 & 1
            int r0 = r0 << r2
            r10 = r10 ^ 1
            int r10 = r10 + r0
            r0 = r1 ^ 28
            r1 = r1 & 28
            int r1 = r1 << r2
            int r0 = r0 + r1
            r1 = r0 | (-27)
            int r1 = r1 << r2
            r0 = r0 ^ (-27)
            int r1 = r1 - r0
            r0 = r9[r1]
            r7 = r5
            r5 = r8
            r8 = r0
            r0 = r7
        L9d:
            int r8 = -r8
            int r8 = -r8
            int r8 = -r8
            r6 = r5 | r8
            int r6 = r6 << r2
            r8 = r8 ^ r5
            int r8 = r6 - r8
            int r5 = com.appsflyer.internal.AFa1uSDK.$10
            r6 = r5 ^ 85
            r5 = r5 & 85
            int r5 = r5 << r2
            int r6 = r6 + r5
            int r6 = r6 % 128
            com.appsflyer.internal.AFa1uSDK.$11 = r6
            r5 = r0
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1uSDK.$$c(byte, int, short):java.lang.String");
    }
}
