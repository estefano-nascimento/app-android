package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzop;
import com.google.android.gms.internal.measurement.zzpw;
import com.google.android.gms.internal.measurement.zzqr;
import com.google.android.gms.internal.measurement.zzra;
import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzlg implements zzgz {
    private static volatile zzlg zzb;
    private long zzA;
    private final Map zzB;
    private final Map zzC;
    private zziq zzD;
    private String zzE;
    long zza;
    private final zzfv zzc;
    private final zzfa zzd;
    private zzam zze;
    private zzfc zzf;
    private zzkr zzg;
    private zzaa zzh;
    private final zzli zzi;
    private zzio zzj;
    private zzka zzk;
    private final zzkv zzl;
    private zzfm zzm;
    private final zzge zzn;
    private boolean zzp;
    private List zzq;
    private int zzr;
    private int zzs;
    private boolean zzt;
    private boolean zzu;
    private boolean zzv;
    private FileLock zzw;
    private FileChannel zzx;
    private List zzy;
    private List zzz;
    private boolean zzo = false;
    private final zzln zzF = new zzlb(this);

    zzlg(zzlh zzlhVar, zzge zzgeVar) {
        Preconditions.checkNotNull(zzlhVar);
        this.zzn = zzge.zzp(zzlhVar.zza, null, null);
        this.zzA = -1L;
        this.zzl = new zzkv(this);
        zzli zzliVar = new zzli(this);
        zzliVar.zzX();
        this.zzi = zzliVar;
        zzfa zzfaVar = new zzfa(this);
        zzfaVar.zzX();
        this.zzd = zzfaVar;
        zzfv zzfvVar = new zzfv(this);
        zzfvVar.zzX();
        this.zzc = zzfvVar;
        this.zzB = new HashMap();
        this.zzC = new HashMap();
        zzaB().zzp(new zzkw(this, zzlhVar));
    }

    static final void zzaa(com.google.android.gms.internal.measurement.zzfs zzfsVar, int i, String str) {
        List listZzp = zzfsVar.zzp();
        for (int i2 = 0; i2 < listZzp.size(); i2++) {
            if ("_err".equals(((com.google.android.gms.internal.measurement.zzfx) listZzp.get(i2)).zzg())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.zzfw zzfwVarZze = com.google.android.gms.internal.measurement.zzfx.zze();
        zzfwVarZze.zzj("_err");
        zzfwVarZze.zzi(Long.valueOf(i).longValue());
        com.google.android.gms.internal.measurement.zzfx zzfxVar = (com.google.android.gms.internal.measurement.zzfx) zzfwVarZze.zzaD();
        com.google.android.gms.internal.measurement.zzfw zzfwVarZze2 = com.google.android.gms.internal.measurement.zzfx.zze();
        zzfwVarZze2.zzj("_ev");
        zzfwVarZze2.zzk(str);
        com.google.android.gms.internal.measurement.zzfx zzfxVar2 = (com.google.android.gms.internal.measurement.zzfx) zzfwVarZze2.zzaD();
        zzfsVar.zzf(zzfxVar);
        zzfsVar.zzf(zzfxVar2);
    }

    static final void zzab(com.google.android.gms.internal.measurement.zzfs zzfsVar, String str) {
        List listZzp = zzfsVar.zzp();
        for (int i = 0; i < listZzp.size(); i++) {
            if (str.equals(((com.google.android.gms.internal.measurement.zzfx) listZzp.get(i)).zzg())) {
                zzfsVar.zzh(i);
                return;
            }
        }
    }

    private final zzq zzac(String str) {
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        zzh zzhVarZzj = zzamVar.zzj(str);
        if (zzhVarZzj == null || TextUtils.isEmpty(zzhVarZzj.zzx())) {
            zzaA().zzc().zzb("No app data available; dropping", str);
            return null;
        }
        Boolean boolZzad = zzad(zzhVarZzj);
        if (boolZzad != null && !boolZzad.booleanValue()) {
            zzaA().zzd().zzb("App version does not match; dropping. appId", zzeu.zzn(str));
            return null;
        }
        String strZzz = zzhVarZzj.zzz();
        String strZzx = zzhVarZzj.zzx();
        long jZzb = zzhVarZzj.zzb();
        String strZzw = zzhVarZzj.zzw();
        long jZzm = zzhVarZzj.zzm();
        long jZzj = zzhVarZzj.zzj();
        boolean zZzal = zzhVarZzj.zzal();
        String strZzy = zzhVarZzj.zzy();
        zzhVarZzj.zza();
        return new zzq(str, strZzz, strZzx, jZzb, strZzw, jZzm, jZzj, (String) null, zZzal, false, strZzy, 0L, 0L, 0, zzhVarZzj.zzak(), false, zzhVarZzj.zzs(), zzhVarZzj.zzr(), zzhVarZzj.zzk(), zzhVarZzj.zzD(), (String) null, zzh(str).zzh(), "", (String) null, zzhVarZzj.zzan(), zzhVarZzj.zzq());
    }

    private final Boolean zzad(zzh zzhVar) {
        try {
            if (zzhVar.zzb() != -2147483648L) {
                if (zzhVar.zzb() == Wrappers.packageManager(this.zzn.zzaw()).getPackageInfo(zzhVar.zzu(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = Wrappers.packageManager(this.zzn.zzaw()).getPackageInfo(zzhVar.zzu(), 0).versionName;
                String strZzx = zzhVar.zzx();
                if (strZzx != null && strZzx.equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final void zzae() {
        zzaB().zzg();
        if (this.zzt || this.zzu || this.zzv) {
            zzaA().zzj().zzd("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzt), Boolean.valueOf(this.zzu), Boolean.valueOf(this.zzv));
            return;
        }
        zzaA().zzj().zza("Stopping uploading service(s)");
        List list = this.zzq;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) Preconditions.checkNotNull(this.zzq)).clear();
    }

    private final void zzaf(com.google.android.gms.internal.measurement.zzgc zzgcVar, long j, boolean z) {
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        String str = true != z ? "_lte" : "_se";
        zzll zzllVarZzp = zzamVar.zzp(zzgcVar.zzaq(), str);
        zzll zzllVar = (zzllVarZzp == null || zzllVarZzp.zze == null) ? new zzll(zzgcVar.zzaq(), TtmlNode.TEXT_EMPHASIS_AUTO, str, zzax().currentTimeMillis(), Long.valueOf(j)) : new zzll(zzgcVar.zzaq(), TtmlNode.TEXT_EMPHASIS_AUTO, str, zzax().currentTimeMillis(), Long.valueOf(((Long) zzllVarZzp.zze).longValue() + j));
        com.google.android.gms.internal.measurement.zzgl zzglVarZzd = com.google.android.gms.internal.measurement.zzgm.zzd();
        zzglVarZzd.zzf(str);
        zzglVarZzd.zzg(zzax().currentTimeMillis());
        zzglVarZzd.zze(((Long) zzllVar.zze).longValue());
        com.google.android.gms.internal.measurement.zzgm zzgmVar = (com.google.android.gms.internal.measurement.zzgm) zzglVarZzd.zzaD();
        int iZza = zzli.zza(zzgcVar, str);
        if (iZza >= 0) {
            zzgcVar.zzan(iZza, zzgmVar);
        } else {
            zzgcVar.zzm(zzgmVar);
        }
        if (j > 0) {
            zzam zzamVar2 = this.zze;
            zzal(zzamVar2);
            zzamVar2.zzL(zzllVar);
            zzaA().zzj().zzc("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", zzllVar.zze);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzag() {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlg.zzag():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:541:0x034d A[Catch: all -> 0x0cce, TryCatch #4 {all -> 0x0cce, blocks: (B:452:0x0010, B:454:0x0028, B:457:0x0030, B:458:0x0043, B:461:0x0057, B:464:0x007e, B:466:0x00b4, B:469:0x00c6, B:471:0x00d0, B:603:0x04f1, B:473:0x00f6, B:475:0x0104, B:478:0x0124, B:480:0x012a, B:482:0x013c, B:484:0x014a, B:486:0x015a, B:487:0x0167, B:488:0x016c, B:491:0x0185, B:501:0x01bb, B:504:0x01c5, B:506:0x01d3, B:510:0x021a, B:507:0x01f0, B:509:0x0201, B:514:0x0229, B:516:0x0255, B:517:0x027f, B:519:0x02b5, B:521:0x02bb, B:524:0x02c7, B:526:0x02fd, B:527:0x0318, B:529:0x031e, B:531:0x032c, B:535:0x033f, B:532:0x0334, B:538:0x0346, B:541:0x034d, B:542:0x0365, B:544:0x037e, B:545:0x038a, B:548:0x0394, B:554:0x03b7, B:551:0x03a6, B:576:0x0436, B:578:0x0442, B:581:0x0455, B:583:0x0466, B:585:0x0472, B:602:0x04dd, B:588:0x0485, B:590:0x0493, B:593:0x04a8, B:595:0x04b9, B:597:0x04c5, B:558:0x03bf, B:560:0x03cb, B:562:0x03d7, B:574:0x041c, B:566:0x03f4, B:569:0x0406, B:571:0x040c, B:573:0x0416, B:606:0x0506, B:608:0x0514, B:610:0x051f, B:621:0x0551, B:611:0x0527, B:613:0x0532, B:615:0x0538, B:618:0x0544, B:620:0x054c, B:622:0x0554, B:623:0x0560, B:626:0x0568, B:628:0x057a, B:629:0x0586, B:631:0x058e, B:635:0x05b3, B:637:0x05d8, B:639:0x05e9, B:641:0x05ef, B:643:0x05fb, B:644:0x062c, B:646:0x0632, B:648:0x0640, B:649:0x0644, B:650:0x0647, B:651:0x064a, B:652:0x0658, B:654:0x065e, B:656:0x066e, B:657:0x0675, B:659:0x0681, B:660:0x0688, B:661:0x068b, B:663:0x06c9, B:664:0x06dc, B:666:0x06e2, B:669:0x06fc, B:671:0x0717, B:673:0x0730, B:675:0x0735, B:677:0x0739, B:679:0x073d, B:681:0x0747, B:682:0x0751, B:684:0x0755, B:686:0x075b, B:687:0x0769, B:688:0x0772, B:757:0x09c9, B:689:0x0777, B:691:0x078e, B:697:0x07aa, B:699:0x07c2, B:700:0x07ca, B:702:0x07d0, B:704:0x07e6, B:710:0x080a, B:712:0x0821, B:713:0x0844, B:715:0x0850, B:717:0x0865, B:719:0x08a6, B:723:0x08be, B:725:0x08c5, B:727:0x08d4, B:729:0x08d8, B:731:0x08dc, B:733:0x08e0, B:734:0x08ec, B:736:0x08f8, B:738:0x08fe, B:740:0x091a, B:741:0x091f, B:756:0x09c6, B:742:0x0939, B:744:0x0941, B:748:0x0968, B:750:0x0994, B:751:0x099e, B:752:0x09ae, B:754:0x09b6, B:745:0x094e, B:695:0x0795, B:758:0x09d4, B:760:0x09e1, B:761:0x09e7, B:762:0x09ef, B:764:0x09f5, B:767:0x0a0f, B:769:0x0a20, B:789:0x0a94, B:791:0x0a9a, B:793:0x0ab2, B:796:0x0ab9, B:801:0x0ae8, B:803:0x0b2a, B:806:0x0b5f, B:807:0x0b63, B:808:0x0b6e, B:810:0x0bb1, B:811:0x0bbe, B:813:0x0bcd, B:817:0x0be7, B:819:0x0c00, B:805:0x0b3c, B:797:0x0ac1, B:799:0x0acd, B:800:0x0ad1, B:820:0x0c18, B:821:0x0c30, B:824:0x0c38, B:825:0x0c3d, B:826:0x0c4d, B:828:0x0c67, B:829:0x0c82, B:830:0x0c8b, B:835:0x0caa, B:834:0x0c97, B:770:0x0a38, B:772:0x0a3e, B:774:0x0a48, B:776:0x0a4f, B:782:0x0a5f, B:784:0x0a66, B:786:0x0a85, B:788:0x0a8c, B:787:0x0a89, B:783:0x0a63, B:775:0x0a4c, B:632:0x0593, B:634:0x0599, B:838:0x0cbc), top: B:852:0x0010, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0365 A[Catch: all -> 0x0cce, TryCatch #4 {all -> 0x0cce, blocks: (B:452:0x0010, B:454:0x0028, B:457:0x0030, B:458:0x0043, B:461:0x0057, B:464:0x007e, B:466:0x00b4, B:469:0x00c6, B:471:0x00d0, B:603:0x04f1, B:473:0x00f6, B:475:0x0104, B:478:0x0124, B:480:0x012a, B:482:0x013c, B:484:0x014a, B:486:0x015a, B:487:0x0167, B:488:0x016c, B:491:0x0185, B:501:0x01bb, B:504:0x01c5, B:506:0x01d3, B:510:0x021a, B:507:0x01f0, B:509:0x0201, B:514:0x0229, B:516:0x0255, B:517:0x027f, B:519:0x02b5, B:521:0x02bb, B:524:0x02c7, B:526:0x02fd, B:527:0x0318, B:529:0x031e, B:531:0x032c, B:535:0x033f, B:532:0x0334, B:538:0x0346, B:541:0x034d, B:542:0x0365, B:544:0x037e, B:545:0x038a, B:548:0x0394, B:554:0x03b7, B:551:0x03a6, B:576:0x0436, B:578:0x0442, B:581:0x0455, B:583:0x0466, B:585:0x0472, B:602:0x04dd, B:588:0x0485, B:590:0x0493, B:593:0x04a8, B:595:0x04b9, B:597:0x04c5, B:558:0x03bf, B:560:0x03cb, B:562:0x03d7, B:574:0x041c, B:566:0x03f4, B:569:0x0406, B:571:0x040c, B:573:0x0416, B:606:0x0506, B:608:0x0514, B:610:0x051f, B:621:0x0551, B:611:0x0527, B:613:0x0532, B:615:0x0538, B:618:0x0544, B:620:0x054c, B:622:0x0554, B:623:0x0560, B:626:0x0568, B:628:0x057a, B:629:0x0586, B:631:0x058e, B:635:0x05b3, B:637:0x05d8, B:639:0x05e9, B:641:0x05ef, B:643:0x05fb, B:644:0x062c, B:646:0x0632, B:648:0x0640, B:649:0x0644, B:650:0x0647, B:651:0x064a, B:652:0x0658, B:654:0x065e, B:656:0x066e, B:657:0x0675, B:659:0x0681, B:660:0x0688, B:661:0x068b, B:663:0x06c9, B:664:0x06dc, B:666:0x06e2, B:669:0x06fc, B:671:0x0717, B:673:0x0730, B:675:0x0735, B:677:0x0739, B:679:0x073d, B:681:0x0747, B:682:0x0751, B:684:0x0755, B:686:0x075b, B:687:0x0769, B:688:0x0772, B:757:0x09c9, B:689:0x0777, B:691:0x078e, B:697:0x07aa, B:699:0x07c2, B:700:0x07ca, B:702:0x07d0, B:704:0x07e6, B:710:0x080a, B:712:0x0821, B:713:0x0844, B:715:0x0850, B:717:0x0865, B:719:0x08a6, B:723:0x08be, B:725:0x08c5, B:727:0x08d4, B:729:0x08d8, B:731:0x08dc, B:733:0x08e0, B:734:0x08ec, B:736:0x08f8, B:738:0x08fe, B:740:0x091a, B:741:0x091f, B:756:0x09c6, B:742:0x0939, B:744:0x0941, B:748:0x0968, B:750:0x0994, B:751:0x099e, B:752:0x09ae, B:754:0x09b6, B:745:0x094e, B:695:0x0795, B:758:0x09d4, B:760:0x09e1, B:761:0x09e7, B:762:0x09ef, B:764:0x09f5, B:767:0x0a0f, B:769:0x0a20, B:789:0x0a94, B:791:0x0a9a, B:793:0x0ab2, B:796:0x0ab9, B:801:0x0ae8, B:803:0x0b2a, B:806:0x0b5f, B:807:0x0b63, B:808:0x0b6e, B:810:0x0bb1, B:811:0x0bbe, B:813:0x0bcd, B:817:0x0be7, B:819:0x0c00, B:805:0x0b3c, B:797:0x0ac1, B:799:0x0acd, B:800:0x0ad1, B:820:0x0c18, B:821:0x0c30, B:824:0x0c38, B:825:0x0c3d, B:826:0x0c4d, B:828:0x0c67, B:829:0x0c82, B:830:0x0c8b, B:835:0x0caa, B:834:0x0c97, B:770:0x0a38, B:772:0x0a3e, B:774:0x0a48, B:776:0x0a4f, B:782:0x0a5f, B:784:0x0a66, B:786:0x0a85, B:788:0x0a8c, B:787:0x0a89, B:783:0x0a63, B:775:0x0a4c, B:632:0x0593, B:634:0x0599, B:838:0x0cbc), top: B:852:0x0010, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:544:0x037e A[Catch: all -> 0x0cce, TryCatch #4 {all -> 0x0cce, blocks: (B:452:0x0010, B:454:0x0028, B:457:0x0030, B:458:0x0043, B:461:0x0057, B:464:0x007e, B:466:0x00b4, B:469:0x00c6, B:471:0x00d0, B:603:0x04f1, B:473:0x00f6, B:475:0x0104, B:478:0x0124, B:480:0x012a, B:482:0x013c, B:484:0x014a, B:486:0x015a, B:487:0x0167, B:488:0x016c, B:491:0x0185, B:501:0x01bb, B:504:0x01c5, B:506:0x01d3, B:510:0x021a, B:507:0x01f0, B:509:0x0201, B:514:0x0229, B:516:0x0255, B:517:0x027f, B:519:0x02b5, B:521:0x02bb, B:524:0x02c7, B:526:0x02fd, B:527:0x0318, B:529:0x031e, B:531:0x032c, B:535:0x033f, B:532:0x0334, B:538:0x0346, B:541:0x034d, B:542:0x0365, B:544:0x037e, B:545:0x038a, B:548:0x0394, B:554:0x03b7, B:551:0x03a6, B:576:0x0436, B:578:0x0442, B:581:0x0455, B:583:0x0466, B:585:0x0472, B:602:0x04dd, B:588:0x0485, B:590:0x0493, B:593:0x04a8, B:595:0x04b9, B:597:0x04c5, B:558:0x03bf, B:560:0x03cb, B:562:0x03d7, B:574:0x041c, B:566:0x03f4, B:569:0x0406, B:571:0x040c, B:573:0x0416, B:606:0x0506, B:608:0x0514, B:610:0x051f, B:621:0x0551, B:611:0x0527, B:613:0x0532, B:615:0x0538, B:618:0x0544, B:620:0x054c, B:622:0x0554, B:623:0x0560, B:626:0x0568, B:628:0x057a, B:629:0x0586, B:631:0x058e, B:635:0x05b3, B:637:0x05d8, B:639:0x05e9, B:641:0x05ef, B:643:0x05fb, B:644:0x062c, B:646:0x0632, B:648:0x0640, B:649:0x0644, B:650:0x0647, B:651:0x064a, B:652:0x0658, B:654:0x065e, B:656:0x066e, B:657:0x0675, B:659:0x0681, B:660:0x0688, B:661:0x068b, B:663:0x06c9, B:664:0x06dc, B:666:0x06e2, B:669:0x06fc, B:671:0x0717, B:673:0x0730, B:675:0x0735, B:677:0x0739, B:679:0x073d, B:681:0x0747, B:682:0x0751, B:684:0x0755, B:686:0x075b, B:687:0x0769, B:688:0x0772, B:757:0x09c9, B:689:0x0777, B:691:0x078e, B:697:0x07aa, B:699:0x07c2, B:700:0x07ca, B:702:0x07d0, B:704:0x07e6, B:710:0x080a, B:712:0x0821, B:713:0x0844, B:715:0x0850, B:717:0x0865, B:719:0x08a6, B:723:0x08be, B:725:0x08c5, B:727:0x08d4, B:729:0x08d8, B:731:0x08dc, B:733:0x08e0, B:734:0x08ec, B:736:0x08f8, B:738:0x08fe, B:740:0x091a, B:741:0x091f, B:756:0x09c6, B:742:0x0939, B:744:0x0941, B:748:0x0968, B:750:0x0994, B:751:0x099e, B:752:0x09ae, B:754:0x09b6, B:745:0x094e, B:695:0x0795, B:758:0x09d4, B:760:0x09e1, B:761:0x09e7, B:762:0x09ef, B:764:0x09f5, B:767:0x0a0f, B:769:0x0a20, B:789:0x0a94, B:791:0x0a9a, B:793:0x0ab2, B:796:0x0ab9, B:801:0x0ae8, B:803:0x0b2a, B:806:0x0b5f, B:807:0x0b63, B:808:0x0b6e, B:810:0x0bb1, B:811:0x0bbe, B:813:0x0bcd, B:817:0x0be7, B:819:0x0c00, B:805:0x0b3c, B:797:0x0ac1, B:799:0x0acd, B:800:0x0ad1, B:820:0x0c18, B:821:0x0c30, B:824:0x0c38, B:825:0x0c3d, B:826:0x0c4d, B:828:0x0c67, B:829:0x0c82, B:830:0x0c8b, B:835:0x0caa, B:834:0x0c97, B:770:0x0a38, B:772:0x0a3e, B:774:0x0a48, B:776:0x0a4f, B:782:0x0a5f, B:784:0x0a66, B:786:0x0a85, B:788:0x0a8c, B:787:0x0a89, B:783:0x0a63, B:775:0x0a4c, B:632:0x0593, B:634:0x0599, B:838:0x0cbc), top: B:852:0x0010, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:575:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0442 A[Catch: all -> 0x0cce, TryCatch #4 {all -> 0x0cce, blocks: (B:452:0x0010, B:454:0x0028, B:457:0x0030, B:458:0x0043, B:461:0x0057, B:464:0x007e, B:466:0x00b4, B:469:0x00c6, B:471:0x00d0, B:603:0x04f1, B:473:0x00f6, B:475:0x0104, B:478:0x0124, B:480:0x012a, B:482:0x013c, B:484:0x014a, B:486:0x015a, B:487:0x0167, B:488:0x016c, B:491:0x0185, B:501:0x01bb, B:504:0x01c5, B:506:0x01d3, B:510:0x021a, B:507:0x01f0, B:509:0x0201, B:514:0x0229, B:516:0x0255, B:517:0x027f, B:519:0x02b5, B:521:0x02bb, B:524:0x02c7, B:526:0x02fd, B:527:0x0318, B:529:0x031e, B:531:0x032c, B:535:0x033f, B:532:0x0334, B:538:0x0346, B:541:0x034d, B:542:0x0365, B:544:0x037e, B:545:0x038a, B:548:0x0394, B:554:0x03b7, B:551:0x03a6, B:576:0x0436, B:578:0x0442, B:581:0x0455, B:583:0x0466, B:585:0x0472, B:602:0x04dd, B:588:0x0485, B:590:0x0493, B:593:0x04a8, B:595:0x04b9, B:597:0x04c5, B:558:0x03bf, B:560:0x03cb, B:562:0x03d7, B:574:0x041c, B:566:0x03f4, B:569:0x0406, B:571:0x040c, B:573:0x0416, B:606:0x0506, B:608:0x0514, B:610:0x051f, B:621:0x0551, B:611:0x0527, B:613:0x0532, B:615:0x0538, B:618:0x0544, B:620:0x054c, B:622:0x0554, B:623:0x0560, B:626:0x0568, B:628:0x057a, B:629:0x0586, B:631:0x058e, B:635:0x05b3, B:637:0x05d8, B:639:0x05e9, B:641:0x05ef, B:643:0x05fb, B:644:0x062c, B:646:0x0632, B:648:0x0640, B:649:0x0644, B:650:0x0647, B:651:0x064a, B:652:0x0658, B:654:0x065e, B:656:0x066e, B:657:0x0675, B:659:0x0681, B:660:0x0688, B:661:0x068b, B:663:0x06c9, B:664:0x06dc, B:666:0x06e2, B:669:0x06fc, B:671:0x0717, B:673:0x0730, B:675:0x0735, B:677:0x0739, B:679:0x073d, B:681:0x0747, B:682:0x0751, B:684:0x0755, B:686:0x075b, B:687:0x0769, B:688:0x0772, B:757:0x09c9, B:689:0x0777, B:691:0x078e, B:697:0x07aa, B:699:0x07c2, B:700:0x07ca, B:702:0x07d0, B:704:0x07e6, B:710:0x080a, B:712:0x0821, B:713:0x0844, B:715:0x0850, B:717:0x0865, B:719:0x08a6, B:723:0x08be, B:725:0x08c5, B:727:0x08d4, B:729:0x08d8, B:731:0x08dc, B:733:0x08e0, B:734:0x08ec, B:736:0x08f8, B:738:0x08fe, B:740:0x091a, B:741:0x091f, B:756:0x09c6, B:742:0x0939, B:744:0x0941, B:748:0x0968, B:750:0x0994, B:751:0x099e, B:752:0x09ae, B:754:0x09b6, B:745:0x094e, B:695:0x0795, B:758:0x09d4, B:760:0x09e1, B:761:0x09e7, B:762:0x09ef, B:764:0x09f5, B:767:0x0a0f, B:769:0x0a20, B:789:0x0a94, B:791:0x0a9a, B:793:0x0ab2, B:796:0x0ab9, B:801:0x0ae8, B:803:0x0b2a, B:806:0x0b5f, B:807:0x0b63, B:808:0x0b6e, B:810:0x0bb1, B:811:0x0bbe, B:813:0x0bcd, B:817:0x0be7, B:819:0x0c00, B:805:0x0b3c, B:797:0x0ac1, B:799:0x0acd, B:800:0x0ad1, B:820:0x0c18, B:821:0x0c30, B:824:0x0c38, B:825:0x0c3d, B:826:0x0c4d, B:828:0x0c67, B:829:0x0c82, B:830:0x0c8b, B:835:0x0caa, B:834:0x0c97, B:770:0x0a38, B:772:0x0a3e, B:774:0x0a48, B:776:0x0a4f, B:782:0x0a5f, B:784:0x0a66, B:786:0x0a85, B:788:0x0a8c, B:787:0x0a89, B:783:0x0a63, B:775:0x0a4c, B:632:0x0593, B:634:0x0599, B:838:0x0cbc), top: B:852:0x0010, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0485 A[Catch: all -> 0x0cce, TryCatch #4 {all -> 0x0cce, blocks: (B:452:0x0010, B:454:0x0028, B:457:0x0030, B:458:0x0043, B:461:0x0057, B:464:0x007e, B:466:0x00b4, B:469:0x00c6, B:471:0x00d0, B:603:0x04f1, B:473:0x00f6, B:475:0x0104, B:478:0x0124, B:480:0x012a, B:482:0x013c, B:484:0x014a, B:486:0x015a, B:487:0x0167, B:488:0x016c, B:491:0x0185, B:501:0x01bb, B:504:0x01c5, B:506:0x01d3, B:510:0x021a, B:507:0x01f0, B:509:0x0201, B:514:0x0229, B:516:0x0255, B:517:0x027f, B:519:0x02b5, B:521:0x02bb, B:524:0x02c7, B:526:0x02fd, B:527:0x0318, B:529:0x031e, B:531:0x032c, B:535:0x033f, B:532:0x0334, B:538:0x0346, B:541:0x034d, B:542:0x0365, B:544:0x037e, B:545:0x038a, B:548:0x0394, B:554:0x03b7, B:551:0x03a6, B:576:0x0436, B:578:0x0442, B:581:0x0455, B:583:0x0466, B:585:0x0472, B:602:0x04dd, B:588:0x0485, B:590:0x0493, B:593:0x04a8, B:595:0x04b9, B:597:0x04c5, B:558:0x03bf, B:560:0x03cb, B:562:0x03d7, B:574:0x041c, B:566:0x03f4, B:569:0x0406, B:571:0x040c, B:573:0x0416, B:606:0x0506, B:608:0x0514, B:610:0x051f, B:621:0x0551, B:611:0x0527, B:613:0x0532, B:615:0x0538, B:618:0x0544, B:620:0x054c, B:622:0x0554, B:623:0x0560, B:626:0x0568, B:628:0x057a, B:629:0x0586, B:631:0x058e, B:635:0x05b3, B:637:0x05d8, B:639:0x05e9, B:641:0x05ef, B:643:0x05fb, B:644:0x062c, B:646:0x0632, B:648:0x0640, B:649:0x0644, B:650:0x0647, B:651:0x064a, B:652:0x0658, B:654:0x065e, B:656:0x066e, B:657:0x0675, B:659:0x0681, B:660:0x0688, B:661:0x068b, B:663:0x06c9, B:664:0x06dc, B:666:0x06e2, B:669:0x06fc, B:671:0x0717, B:673:0x0730, B:675:0x0735, B:677:0x0739, B:679:0x073d, B:681:0x0747, B:682:0x0751, B:684:0x0755, B:686:0x075b, B:687:0x0769, B:688:0x0772, B:757:0x09c9, B:689:0x0777, B:691:0x078e, B:697:0x07aa, B:699:0x07c2, B:700:0x07ca, B:702:0x07d0, B:704:0x07e6, B:710:0x080a, B:712:0x0821, B:713:0x0844, B:715:0x0850, B:717:0x0865, B:719:0x08a6, B:723:0x08be, B:725:0x08c5, B:727:0x08d4, B:729:0x08d8, B:731:0x08dc, B:733:0x08e0, B:734:0x08ec, B:736:0x08f8, B:738:0x08fe, B:740:0x091a, B:741:0x091f, B:756:0x09c6, B:742:0x0939, B:744:0x0941, B:748:0x0968, B:750:0x0994, B:751:0x099e, B:752:0x09ae, B:754:0x09b6, B:745:0x094e, B:695:0x0795, B:758:0x09d4, B:760:0x09e1, B:761:0x09e7, B:762:0x09ef, B:764:0x09f5, B:767:0x0a0f, B:769:0x0a20, B:789:0x0a94, B:791:0x0a9a, B:793:0x0ab2, B:796:0x0ab9, B:801:0x0ae8, B:803:0x0b2a, B:806:0x0b5f, B:807:0x0b63, B:808:0x0b6e, B:810:0x0bb1, B:811:0x0bbe, B:813:0x0bcd, B:817:0x0be7, B:819:0x0c00, B:805:0x0b3c, B:797:0x0ac1, B:799:0x0acd, B:800:0x0ad1, B:820:0x0c18, B:821:0x0c30, B:824:0x0c38, B:825:0x0c3d, B:826:0x0c4d, B:828:0x0c67, B:829:0x0c82, B:830:0x0c8b, B:835:0x0caa, B:834:0x0c97, B:770:0x0a38, B:772:0x0a3e, B:774:0x0a48, B:776:0x0a4f, B:782:0x0a5f, B:784:0x0a66, B:786:0x0a85, B:788:0x0a8c, B:787:0x0a89, B:783:0x0a63, B:775:0x0a4c, B:632:0x0593, B:634:0x0599, B:838:0x0cbc), top: B:852:0x0010, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0527 A[Catch: all -> 0x0cce, TryCatch #4 {all -> 0x0cce, blocks: (B:452:0x0010, B:454:0x0028, B:457:0x0030, B:458:0x0043, B:461:0x0057, B:464:0x007e, B:466:0x00b4, B:469:0x00c6, B:471:0x00d0, B:603:0x04f1, B:473:0x00f6, B:475:0x0104, B:478:0x0124, B:480:0x012a, B:482:0x013c, B:484:0x014a, B:486:0x015a, B:487:0x0167, B:488:0x016c, B:491:0x0185, B:501:0x01bb, B:504:0x01c5, B:506:0x01d3, B:510:0x021a, B:507:0x01f0, B:509:0x0201, B:514:0x0229, B:516:0x0255, B:517:0x027f, B:519:0x02b5, B:521:0x02bb, B:524:0x02c7, B:526:0x02fd, B:527:0x0318, B:529:0x031e, B:531:0x032c, B:535:0x033f, B:532:0x0334, B:538:0x0346, B:541:0x034d, B:542:0x0365, B:544:0x037e, B:545:0x038a, B:548:0x0394, B:554:0x03b7, B:551:0x03a6, B:576:0x0436, B:578:0x0442, B:581:0x0455, B:583:0x0466, B:585:0x0472, B:602:0x04dd, B:588:0x0485, B:590:0x0493, B:593:0x04a8, B:595:0x04b9, B:597:0x04c5, B:558:0x03bf, B:560:0x03cb, B:562:0x03d7, B:574:0x041c, B:566:0x03f4, B:569:0x0406, B:571:0x040c, B:573:0x0416, B:606:0x0506, B:608:0x0514, B:610:0x051f, B:621:0x0551, B:611:0x0527, B:613:0x0532, B:615:0x0538, B:618:0x0544, B:620:0x054c, B:622:0x0554, B:623:0x0560, B:626:0x0568, B:628:0x057a, B:629:0x0586, B:631:0x058e, B:635:0x05b3, B:637:0x05d8, B:639:0x05e9, B:641:0x05ef, B:643:0x05fb, B:644:0x062c, B:646:0x0632, B:648:0x0640, B:649:0x0644, B:650:0x0647, B:651:0x064a, B:652:0x0658, B:654:0x065e, B:656:0x066e, B:657:0x0675, B:659:0x0681, B:660:0x0688, B:661:0x068b, B:663:0x06c9, B:664:0x06dc, B:666:0x06e2, B:669:0x06fc, B:671:0x0717, B:673:0x0730, B:675:0x0735, B:677:0x0739, B:679:0x073d, B:681:0x0747, B:682:0x0751, B:684:0x0755, B:686:0x075b, B:687:0x0769, B:688:0x0772, B:757:0x09c9, B:689:0x0777, B:691:0x078e, B:697:0x07aa, B:699:0x07c2, B:700:0x07ca, B:702:0x07d0, B:704:0x07e6, B:710:0x080a, B:712:0x0821, B:713:0x0844, B:715:0x0850, B:717:0x0865, B:719:0x08a6, B:723:0x08be, B:725:0x08c5, B:727:0x08d4, B:729:0x08d8, B:731:0x08dc, B:733:0x08e0, B:734:0x08ec, B:736:0x08f8, B:738:0x08fe, B:740:0x091a, B:741:0x091f, B:756:0x09c6, B:742:0x0939, B:744:0x0941, B:748:0x0968, B:750:0x0994, B:751:0x099e, B:752:0x09ae, B:754:0x09b6, B:745:0x094e, B:695:0x0795, B:758:0x09d4, B:760:0x09e1, B:761:0x09e7, B:762:0x09ef, B:764:0x09f5, B:767:0x0a0f, B:769:0x0a20, B:789:0x0a94, B:791:0x0a9a, B:793:0x0ab2, B:796:0x0ab9, B:801:0x0ae8, B:803:0x0b2a, B:806:0x0b5f, B:807:0x0b63, B:808:0x0b6e, B:810:0x0bb1, B:811:0x0bbe, B:813:0x0bcd, B:817:0x0be7, B:819:0x0c00, B:805:0x0b3c, B:797:0x0ac1, B:799:0x0acd, B:800:0x0ad1, B:820:0x0c18, B:821:0x0c30, B:824:0x0c38, B:825:0x0c3d, B:826:0x0c4d, B:828:0x0c67, B:829:0x0c82, B:830:0x0c8b, B:835:0x0caa, B:834:0x0c97, B:770:0x0a38, B:772:0x0a3e, B:774:0x0a48, B:776:0x0a4f, B:782:0x0a5f, B:784:0x0a66, B:786:0x0a85, B:788:0x0a8c, B:787:0x0a89, B:783:0x0a63, B:775:0x0a4c, B:632:0x0593, B:634:0x0599, B:838:0x0cbc), top: B:852:0x0010, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:699:0x07c2 A[Catch: all -> 0x0cce, TryCatch #4 {all -> 0x0cce, blocks: (B:452:0x0010, B:454:0x0028, B:457:0x0030, B:458:0x0043, B:461:0x0057, B:464:0x007e, B:466:0x00b4, B:469:0x00c6, B:471:0x00d0, B:603:0x04f1, B:473:0x00f6, B:475:0x0104, B:478:0x0124, B:480:0x012a, B:482:0x013c, B:484:0x014a, B:486:0x015a, B:487:0x0167, B:488:0x016c, B:491:0x0185, B:501:0x01bb, B:504:0x01c5, B:506:0x01d3, B:510:0x021a, B:507:0x01f0, B:509:0x0201, B:514:0x0229, B:516:0x0255, B:517:0x027f, B:519:0x02b5, B:521:0x02bb, B:524:0x02c7, B:526:0x02fd, B:527:0x0318, B:529:0x031e, B:531:0x032c, B:535:0x033f, B:532:0x0334, B:538:0x0346, B:541:0x034d, B:542:0x0365, B:544:0x037e, B:545:0x038a, B:548:0x0394, B:554:0x03b7, B:551:0x03a6, B:576:0x0436, B:578:0x0442, B:581:0x0455, B:583:0x0466, B:585:0x0472, B:602:0x04dd, B:588:0x0485, B:590:0x0493, B:593:0x04a8, B:595:0x04b9, B:597:0x04c5, B:558:0x03bf, B:560:0x03cb, B:562:0x03d7, B:574:0x041c, B:566:0x03f4, B:569:0x0406, B:571:0x040c, B:573:0x0416, B:606:0x0506, B:608:0x0514, B:610:0x051f, B:621:0x0551, B:611:0x0527, B:613:0x0532, B:615:0x0538, B:618:0x0544, B:620:0x054c, B:622:0x0554, B:623:0x0560, B:626:0x0568, B:628:0x057a, B:629:0x0586, B:631:0x058e, B:635:0x05b3, B:637:0x05d8, B:639:0x05e9, B:641:0x05ef, B:643:0x05fb, B:644:0x062c, B:646:0x0632, B:648:0x0640, B:649:0x0644, B:650:0x0647, B:651:0x064a, B:652:0x0658, B:654:0x065e, B:656:0x066e, B:657:0x0675, B:659:0x0681, B:660:0x0688, B:661:0x068b, B:663:0x06c9, B:664:0x06dc, B:666:0x06e2, B:669:0x06fc, B:671:0x0717, B:673:0x0730, B:675:0x0735, B:677:0x0739, B:679:0x073d, B:681:0x0747, B:682:0x0751, B:684:0x0755, B:686:0x075b, B:687:0x0769, B:688:0x0772, B:757:0x09c9, B:689:0x0777, B:691:0x078e, B:697:0x07aa, B:699:0x07c2, B:700:0x07ca, B:702:0x07d0, B:704:0x07e6, B:710:0x080a, B:712:0x0821, B:713:0x0844, B:715:0x0850, B:717:0x0865, B:719:0x08a6, B:723:0x08be, B:725:0x08c5, B:727:0x08d4, B:729:0x08d8, B:731:0x08dc, B:733:0x08e0, B:734:0x08ec, B:736:0x08f8, B:738:0x08fe, B:740:0x091a, B:741:0x091f, B:756:0x09c6, B:742:0x0939, B:744:0x0941, B:748:0x0968, B:750:0x0994, B:751:0x099e, B:752:0x09ae, B:754:0x09b6, B:745:0x094e, B:695:0x0795, B:758:0x09d4, B:760:0x09e1, B:761:0x09e7, B:762:0x09ef, B:764:0x09f5, B:767:0x0a0f, B:769:0x0a20, B:789:0x0a94, B:791:0x0a9a, B:793:0x0ab2, B:796:0x0ab9, B:801:0x0ae8, B:803:0x0b2a, B:806:0x0b5f, B:807:0x0b63, B:808:0x0b6e, B:810:0x0bb1, B:811:0x0bbe, B:813:0x0bcd, B:817:0x0be7, B:819:0x0c00, B:805:0x0b3c, B:797:0x0ac1, B:799:0x0acd, B:800:0x0ad1, B:820:0x0c18, B:821:0x0c30, B:824:0x0c38, B:825:0x0c3d, B:826:0x0c4d, B:828:0x0c67, B:829:0x0c82, B:830:0x0c8b, B:835:0x0caa, B:834:0x0c97, B:770:0x0a38, B:772:0x0a3e, B:774:0x0a48, B:776:0x0a4f, B:782:0x0a5f, B:784:0x0a66, B:786:0x0a85, B:788:0x0a8c, B:787:0x0a89, B:783:0x0a63, B:775:0x0a4c, B:632:0x0593, B:634:0x0599, B:838:0x0cbc), top: B:852:0x0010, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:709:0x0808 A[PHI: r12 r18
      0x0808: PHI (r12v15 java.lang.String) = (r12v14 java.lang.String), (r12v26 java.lang.String) binds: [B:698:0x07c0, B:892:0x0808] A[DONT_GENERATE, DONT_INLINE]
      0x0808: PHI (r18v2 java.lang.String) = (r18v1 java.lang.String), (r18v5 java.lang.String) binds: [B:698:0x07c0, B:892:0x0808] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:712:0x0821 A[Catch: all -> 0x0cce, TryCatch #4 {all -> 0x0cce, blocks: (B:452:0x0010, B:454:0x0028, B:457:0x0030, B:458:0x0043, B:461:0x0057, B:464:0x007e, B:466:0x00b4, B:469:0x00c6, B:471:0x00d0, B:603:0x04f1, B:473:0x00f6, B:475:0x0104, B:478:0x0124, B:480:0x012a, B:482:0x013c, B:484:0x014a, B:486:0x015a, B:487:0x0167, B:488:0x016c, B:491:0x0185, B:501:0x01bb, B:504:0x01c5, B:506:0x01d3, B:510:0x021a, B:507:0x01f0, B:509:0x0201, B:514:0x0229, B:516:0x0255, B:517:0x027f, B:519:0x02b5, B:521:0x02bb, B:524:0x02c7, B:526:0x02fd, B:527:0x0318, B:529:0x031e, B:531:0x032c, B:535:0x033f, B:532:0x0334, B:538:0x0346, B:541:0x034d, B:542:0x0365, B:544:0x037e, B:545:0x038a, B:548:0x0394, B:554:0x03b7, B:551:0x03a6, B:576:0x0436, B:578:0x0442, B:581:0x0455, B:583:0x0466, B:585:0x0472, B:602:0x04dd, B:588:0x0485, B:590:0x0493, B:593:0x04a8, B:595:0x04b9, B:597:0x04c5, B:558:0x03bf, B:560:0x03cb, B:562:0x03d7, B:574:0x041c, B:566:0x03f4, B:569:0x0406, B:571:0x040c, B:573:0x0416, B:606:0x0506, B:608:0x0514, B:610:0x051f, B:621:0x0551, B:611:0x0527, B:613:0x0532, B:615:0x0538, B:618:0x0544, B:620:0x054c, B:622:0x0554, B:623:0x0560, B:626:0x0568, B:628:0x057a, B:629:0x0586, B:631:0x058e, B:635:0x05b3, B:637:0x05d8, B:639:0x05e9, B:641:0x05ef, B:643:0x05fb, B:644:0x062c, B:646:0x0632, B:648:0x0640, B:649:0x0644, B:650:0x0647, B:651:0x064a, B:652:0x0658, B:654:0x065e, B:656:0x066e, B:657:0x0675, B:659:0x0681, B:660:0x0688, B:661:0x068b, B:663:0x06c9, B:664:0x06dc, B:666:0x06e2, B:669:0x06fc, B:671:0x0717, B:673:0x0730, B:675:0x0735, B:677:0x0739, B:679:0x073d, B:681:0x0747, B:682:0x0751, B:684:0x0755, B:686:0x075b, B:687:0x0769, B:688:0x0772, B:757:0x09c9, B:689:0x0777, B:691:0x078e, B:697:0x07aa, B:699:0x07c2, B:700:0x07ca, B:702:0x07d0, B:704:0x07e6, B:710:0x080a, B:712:0x0821, B:713:0x0844, B:715:0x0850, B:717:0x0865, B:719:0x08a6, B:723:0x08be, B:725:0x08c5, B:727:0x08d4, B:729:0x08d8, B:731:0x08dc, B:733:0x08e0, B:734:0x08ec, B:736:0x08f8, B:738:0x08fe, B:740:0x091a, B:741:0x091f, B:756:0x09c6, B:742:0x0939, B:744:0x0941, B:748:0x0968, B:750:0x0994, B:751:0x099e, B:752:0x09ae, B:754:0x09b6, B:745:0x094e, B:695:0x0795, B:758:0x09d4, B:760:0x09e1, B:761:0x09e7, B:762:0x09ef, B:764:0x09f5, B:767:0x0a0f, B:769:0x0a20, B:789:0x0a94, B:791:0x0a9a, B:793:0x0ab2, B:796:0x0ab9, B:801:0x0ae8, B:803:0x0b2a, B:806:0x0b5f, B:807:0x0b63, B:808:0x0b6e, B:810:0x0bb1, B:811:0x0bbe, B:813:0x0bcd, B:817:0x0be7, B:819:0x0c00, B:805:0x0b3c, B:797:0x0ac1, B:799:0x0acd, B:800:0x0ad1, B:820:0x0c18, B:821:0x0c30, B:824:0x0c38, B:825:0x0c3d, B:826:0x0c4d, B:828:0x0c67, B:829:0x0c82, B:830:0x0c8b, B:835:0x0caa, B:834:0x0c97, B:770:0x0a38, B:772:0x0a3e, B:774:0x0a48, B:776:0x0a4f, B:782:0x0a5f, B:784:0x0a66, B:786:0x0a85, B:788:0x0a8c, B:787:0x0a89, B:783:0x0a63, B:775:0x0a4c, B:632:0x0593, B:634:0x0599, B:838:0x0cbc), top: B:852:0x0010, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:713:0x0844 A[Catch: all -> 0x0cce, TryCatch #4 {all -> 0x0cce, blocks: (B:452:0x0010, B:454:0x0028, B:457:0x0030, B:458:0x0043, B:461:0x0057, B:464:0x007e, B:466:0x00b4, B:469:0x00c6, B:471:0x00d0, B:603:0x04f1, B:473:0x00f6, B:475:0x0104, B:478:0x0124, B:480:0x012a, B:482:0x013c, B:484:0x014a, B:486:0x015a, B:487:0x0167, B:488:0x016c, B:491:0x0185, B:501:0x01bb, B:504:0x01c5, B:506:0x01d3, B:510:0x021a, B:507:0x01f0, B:509:0x0201, B:514:0x0229, B:516:0x0255, B:517:0x027f, B:519:0x02b5, B:521:0x02bb, B:524:0x02c7, B:526:0x02fd, B:527:0x0318, B:529:0x031e, B:531:0x032c, B:535:0x033f, B:532:0x0334, B:538:0x0346, B:541:0x034d, B:542:0x0365, B:544:0x037e, B:545:0x038a, B:548:0x0394, B:554:0x03b7, B:551:0x03a6, B:576:0x0436, B:578:0x0442, B:581:0x0455, B:583:0x0466, B:585:0x0472, B:602:0x04dd, B:588:0x0485, B:590:0x0493, B:593:0x04a8, B:595:0x04b9, B:597:0x04c5, B:558:0x03bf, B:560:0x03cb, B:562:0x03d7, B:574:0x041c, B:566:0x03f4, B:569:0x0406, B:571:0x040c, B:573:0x0416, B:606:0x0506, B:608:0x0514, B:610:0x051f, B:621:0x0551, B:611:0x0527, B:613:0x0532, B:615:0x0538, B:618:0x0544, B:620:0x054c, B:622:0x0554, B:623:0x0560, B:626:0x0568, B:628:0x057a, B:629:0x0586, B:631:0x058e, B:635:0x05b3, B:637:0x05d8, B:639:0x05e9, B:641:0x05ef, B:643:0x05fb, B:644:0x062c, B:646:0x0632, B:648:0x0640, B:649:0x0644, B:650:0x0647, B:651:0x064a, B:652:0x0658, B:654:0x065e, B:656:0x066e, B:657:0x0675, B:659:0x0681, B:660:0x0688, B:661:0x068b, B:663:0x06c9, B:664:0x06dc, B:666:0x06e2, B:669:0x06fc, B:671:0x0717, B:673:0x0730, B:675:0x0735, B:677:0x0739, B:679:0x073d, B:681:0x0747, B:682:0x0751, B:684:0x0755, B:686:0x075b, B:687:0x0769, B:688:0x0772, B:757:0x09c9, B:689:0x0777, B:691:0x078e, B:697:0x07aa, B:699:0x07c2, B:700:0x07ca, B:702:0x07d0, B:704:0x07e6, B:710:0x080a, B:712:0x0821, B:713:0x0844, B:715:0x0850, B:717:0x0865, B:719:0x08a6, B:723:0x08be, B:725:0x08c5, B:727:0x08d4, B:729:0x08d8, B:731:0x08dc, B:733:0x08e0, B:734:0x08ec, B:736:0x08f8, B:738:0x08fe, B:740:0x091a, B:741:0x091f, B:756:0x09c6, B:742:0x0939, B:744:0x0941, B:748:0x0968, B:750:0x0994, B:751:0x099e, B:752:0x09ae, B:754:0x09b6, B:745:0x094e, B:695:0x0795, B:758:0x09d4, B:760:0x09e1, B:761:0x09e7, B:762:0x09ef, B:764:0x09f5, B:767:0x0a0f, B:769:0x0a20, B:789:0x0a94, B:791:0x0a9a, B:793:0x0ab2, B:796:0x0ab9, B:801:0x0ae8, B:803:0x0b2a, B:806:0x0b5f, B:807:0x0b63, B:808:0x0b6e, B:810:0x0bb1, B:811:0x0bbe, B:813:0x0bcd, B:817:0x0be7, B:819:0x0c00, B:805:0x0b3c, B:797:0x0ac1, B:799:0x0acd, B:800:0x0ad1, B:820:0x0c18, B:821:0x0c30, B:824:0x0c38, B:825:0x0c3d, B:826:0x0c4d, B:828:0x0c67, B:829:0x0c82, B:830:0x0c8b, B:835:0x0caa, B:834:0x0c97, B:770:0x0a38, B:772:0x0a3e, B:774:0x0a48, B:776:0x0a4f, B:782:0x0a5f, B:784:0x0a66, B:786:0x0a85, B:788:0x0a8c, B:787:0x0a89, B:783:0x0a63, B:775:0x0a4c, B:632:0x0593, B:634:0x0599, B:838:0x0cbc), top: B:852:0x0010, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:718:0x08a4 A[PHI: r3
      0x08a4: PHI (r3v20 com.google.android.gms.measurement.internal.zzas) = (r3v19 com.google.android.gms.measurement.internal.zzas), (r3v31 com.google.android.gms.measurement.internal.zzas) binds: [B:714:0x084e, B:716:0x0863] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:805:0x0b3c A[Catch: all -> 0x0cce, TryCatch #4 {all -> 0x0cce, blocks: (B:452:0x0010, B:454:0x0028, B:457:0x0030, B:458:0x0043, B:461:0x0057, B:464:0x007e, B:466:0x00b4, B:469:0x00c6, B:471:0x00d0, B:603:0x04f1, B:473:0x00f6, B:475:0x0104, B:478:0x0124, B:480:0x012a, B:482:0x013c, B:484:0x014a, B:486:0x015a, B:487:0x0167, B:488:0x016c, B:491:0x0185, B:501:0x01bb, B:504:0x01c5, B:506:0x01d3, B:510:0x021a, B:507:0x01f0, B:509:0x0201, B:514:0x0229, B:516:0x0255, B:517:0x027f, B:519:0x02b5, B:521:0x02bb, B:524:0x02c7, B:526:0x02fd, B:527:0x0318, B:529:0x031e, B:531:0x032c, B:535:0x033f, B:532:0x0334, B:538:0x0346, B:541:0x034d, B:542:0x0365, B:544:0x037e, B:545:0x038a, B:548:0x0394, B:554:0x03b7, B:551:0x03a6, B:576:0x0436, B:578:0x0442, B:581:0x0455, B:583:0x0466, B:585:0x0472, B:602:0x04dd, B:588:0x0485, B:590:0x0493, B:593:0x04a8, B:595:0x04b9, B:597:0x04c5, B:558:0x03bf, B:560:0x03cb, B:562:0x03d7, B:574:0x041c, B:566:0x03f4, B:569:0x0406, B:571:0x040c, B:573:0x0416, B:606:0x0506, B:608:0x0514, B:610:0x051f, B:621:0x0551, B:611:0x0527, B:613:0x0532, B:615:0x0538, B:618:0x0544, B:620:0x054c, B:622:0x0554, B:623:0x0560, B:626:0x0568, B:628:0x057a, B:629:0x0586, B:631:0x058e, B:635:0x05b3, B:637:0x05d8, B:639:0x05e9, B:641:0x05ef, B:643:0x05fb, B:644:0x062c, B:646:0x0632, B:648:0x0640, B:649:0x0644, B:650:0x0647, B:651:0x064a, B:652:0x0658, B:654:0x065e, B:656:0x066e, B:657:0x0675, B:659:0x0681, B:660:0x0688, B:661:0x068b, B:663:0x06c9, B:664:0x06dc, B:666:0x06e2, B:669:0x06fc, B:671:0x0717, B:673:0x0730, B:675:0x0735, B:677:0x0739, B:679:0x073d, B:681:0x0747, B:682:0x0751, B:684:0x0755, B:686:0x075b, B:687:0x0769, B:688:0x0772, B:757:0x09c9, B:689:0x0777, B:691:0x078e, B:697:0x07aa, B:699:0x07c2, B:700:0x07ca, B:702:0x07d0, B:704:0x07e6, B:710:0x080a, B:712:0x0821, B:713:0x0844, B:715:0x0850, B:717:0x0865, B:719:0x08a6, B:723:0x08be, B:725:0x08c5, B:727:0x08d4, B:729:0x08d8, B:731:0x08dc, B:733:0x08e0, B:734:0x08ec, B:736:0x08f8, B:738:0x08fe, B:740:0x091a, B:741:0x091f, B:756:0x09c6, B:742:0x0939, B:744:0x0941, B:748:0x0968, B:750:0x0994, B:751:0x099e, B:752:0x09ae, B:754:0x09b6, B:745:0x094e, B:695:0x0795, B:758:0x09d4, B:760:0x09e1, B:761:0x09e7, B:762:0x09ef, B:764:0x09f5, B:767:0x0a0f, B:769:0x0a20, B:789:0x0a94, B:791:0x0a9a, B:793:0x0ab2, B:796:0x0ab9, B:801:0x0ae8, B:803:0x0b2a, B:806:0x0b5f, B:807:0x0b63, B:808:0x0b6e, B:810:0x0bb1, B:811:0x0bbe, B:813:0x0bcd, B:817:0x0be7, B:819:0x0c00, B:805:0x0b3c, B:797:0x0ac1, B:799:0x0acd, B:800:0x0ad1, B:820:0x0c18, B:821:0x0c30, B:824:0x0c38, B:825:0x0c3d, B:826:0x0c4d, B:828:0x0c67, B:829:0x0c82, B:830:0x0c8b, B:835:0x0caa, B:834:0x0c97, B:770:0x0a38, B:772:0x0a3e, B:774:0x0a48, B:776:0x0a4f, B:782:0x0a5f, B:784:0x0a66, B:786:0x0a85, B:788:0x0a8c, B:787:0x0a89, B:783:0x0a63, B:775:0x0a4c, B:632:0x0593, B:634:0x0599, B:838:0x0cbc), top: B:852:0x0010, inners: #0, #1, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean zzah(java.lang.String r46, long r47) {
        /*
            Method dump skipped, instruction units count: 3289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlg.zzah(java.lang.String, long):boolean");
    }

    private final boolean zzai() {
        zzaB().zzg();
        zzB();
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        if (zzamVar.zzF()) {
            return true;
        }
        zzam zzamVar2 = this.zze;
        zzal(zzamVar2);
        return !TextUtils.isEmpty(zzamVar2.zzr());
    }

    private final boolean zzaj(com.google.android.gms.internal.measurement.zzfs zzfsVar, com.google.android.gms.internal.measurement.zzfs zzfsVar2) {
        Preconditions.checkArgument("_e".equals(zzfsVar.zzo()));
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzfx zzfxVarZzB = zzli.zzB((com.google.android.gms.internal.measurement.zzft) zzfsVar.zzaD(), "_sc");
        String strZzh = zzfxVarZzB == null ? null : zzfxVarZzB.zzh();
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzfx zzfxVarZzB2 = zzli.zzB((com.google.android.gms.internal.measurement.zzft) zzfsVar2.zzaD(), "_pc");
        String strZzh2 = zzfxVarZzB2 != null ? zzfxVarZzB2.zzh() : null;
        if (strZzh2 == null || !strZzh2.equals(strZzh)) {
            return false;
        }
        Preconditions.checkArgument("_e".equals(zzfsVar.zzo()));
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzfx zzfxVarZzB3 = zzli.zzB((com.google.android.gms.internal.measurement.zzft) zzfsVar.zzaD(), "_et");
        if (zzfxVarZzB3 == null || !zzfxVarZzB3.zzw() || zzfxVarZzB3.zzd() <= 0) {
            return true;
        }
        long jZzd = zzfxVarZzB3.zzd();
        zzal(this.zzi);
        com.google.android.gms.internal.measurement.zzfx zzfxVarZzB4 = zzli.zzB((com.google.android.gms.internal.measurement.zzft) zzfsVar2.zzaD(), "_et");
        if (zzfxVarZzB4 != null && zzfxVarZzB4.zzd() > 0) {
            jZzd += zzfxVarZzB4.zzd();
        }
        zzal(this.zzi);
        zzli.zzz(zzfsVar2, "_et", Long.valueOf(jZzd));
        zzal(this.zzi);
        zzli.zzz(zzfsVar, "_fr", 1L);
        return true;
    }

    private static final boolean zzak(zzq zzqVar) {
        return (TextUtils.isEmpty(zzqVar.zzb) && TextUtils.isEmpty(zzqVar.zzq)) ? false : true;
    }

    private static final zzkt zzal(zzkt zzktVar) {
        if (zzktVar == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (zzktVar.zzY()) {
            return zzktVar;
        }
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(String.valueOf(zzktVar.getClass()))));
    }

    public static zzlg zzt(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzb == null) {
            synchronized (zzlg.class) {
                if (zzb == null) {
                    zzb = new zzlg((zzlh) Preconditions.checkNotNull(new zzlh(context)), null);
                }
            }
        }
        return zzb;
    }

    static /* synthetic */ void zzy(zzlg zzlgVar, zzlh zzlhVar) {
        zzlgVar.zzaB().zzg();
        zzlgVar.zzm = new zzfm(zzlgVar);
        zzam zzamVar = new zzam(zzlgVar);
        zzamVar.zzX();
        zzlgVar.zze = zzamVar;
        zzlgVar.zzg().zzq((zzaf) Preconditions.checkNotNull(zzlgVar.zzc));
        zzka zzkaVar = new zzka(zzlgVar);
        zzkaVar.zzX();
        zzlgVar.zzk = zzkaVar;
        zzaa zzaaVar = new zzaa(zzlgVar);
        zzaaVar.zzX();
        zzlgVar.zzh = zzaaVar;
        zzio zzioVar = new zzio(zzlgVar);
        zzioVar.zzX();
        zzlgVar.zzj = zzioVar;
        zzkr zzkrVar = new zzkr(zzlgVar);
        zzkrVar.zzX();
        zzlgVar.zzg = zzkrVar;
        zzlgVar.zzf = new zzfc(zzlgVar);
        if (zzlgVar.zzr != zzlgVar.zzs) {
            zzlgVar.zzaA().zzd().zzc("Not all upload components initialized", Integer.valueOf(zzlgVar.zzr), Integer.valueOf(zzlgVar.zzs));
        }
        zzlgVar.zzo = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void zzA() {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlg.zzA():void");
    }

    final void zzB() {
        if (!this.zzo) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    final void zzC(String str, com.google.android.gms.internal.measurement.zzgc zzgcVar) throws Throwable {
        int iZza;
        int iIndexOf;
        zzfv zzfvVar = this.zzc;
        zzal(zzfvVar);
        Set setZzk = zzfvVar.zzk(str);
        if (setZzk != null) {
            zzgcVar.zzi(setZzk);
        }
        zzfv zzfvVar2 = this.zzc;
        zzal(zzfvVar2);
        if (zzfvVar2.zzv(str)) {
            zzgcVar.zzp();
        }
        zzfv zzfvVar3 = this.zzc;
        zzal(zzfvVar3);
        if (zzfvVar3.zzy(str)) {
            if (zzg().zzs(str, zzeh.zzar)) {
                String strZzas = zzgcVar.zzas();
                if (!TextUtils.isEmpty(strZzas) && (iIndexOf = strZzas.indexOf(".")) != -1) {
                    zzgcVar.zzY(strZzas.substring(0, iIndexOf));
                }
            } else {
                zzgcVar.zzu();
            }
        }
        zzfv zzfvVar4 = this.zzc;
        zzal(zzfvVar4);
        if (zzfvVar4.zzz(str) && (iZza = zzli.zza(zzgcVar, "_id")) != -1) {
            zzgcVar.zzB(iZza);
        }
        zzfv zzfvVar5 = this.zzc;
        zzal(zzfvVar5);
        if (zzfvVar5.zzx(str)) {
            zzgcVar.zzq();
        }
        zzfv zzfvVar6 = this.zzc;
        zzal(zzfvVar6);
        if (zzfvVar6.zzu(str)) {
            zzgcVar.zzn();
            zzlf zzlfVar = (zzlf) this.zzC.get(str);
            if (zzlfVar == null || zzlfVar.zzb + zzg().zzi(str, zzeh.zzT) < zzax().elapsedRealtime()) {
                zzlfVar = new zzlf(this);
                this.zzC.put(str, zzlfVar);
            }
            zzgcVar.zzR(zzlfVar.zza);
        }
        zzfv zzfvVar7 = this.zzc;
        zzal(zzfvVar7);
        if (zzfvVar7.zzw(str)) {
            zzgcVar.zzy();
        }
    }

    final void zzD(zzh zzhVar) throws Throwable {
        zzaB().zzg();
        if (TextUtils.isEmpty(zzhVar.zzz()) && TextUtils.isEmpty(zzhVar.zzs())) {
            zzI((String) Preconditions.checkNotNull(zzhVar.zzu()), 204, null, null, null);
            return;
        }
        zzkv zzkvVar = this.zzl;
        Uri.Builder builder = new Uri.Builder();
        String strZzz = zzhVar.zzz();
        if (TextUtils.isEmpty(strZzz)) {
            strZzz = zzhVar.zzs();
        }
        ArrayMap arrayMap = null;
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) zzeh.zze.zza(null)).encodedAuthority((String) zzeh.zzf.zza(null)).path("config/app/".concat(String.valueOf(strZzz))).appendQueryParameter("platform", EventMetricsAggregator.TECHNOLOGY_TYPE);
        zzkvVar.zzt.zzf().zzh();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(77000L)).appendQueryParameter("runtime_version", AdkSettings.PLATFORM_TYPE_MOBILE);
        String string = builder.build().toString();
        try {
            String str = (String) Preconditions.checkNotNull(zzhVar.zzu());
            URL url = new URL(string);
            zzaA().zzj().zzb("Fetching remote configuration", str);
            zzfv zzfvVar = this.zzc;
            zzal(zzfvVar);
            com.google.android.gms.internal.measurement.zzff zzffVarZze = zzfvVar.zze(str);
            zzfv zzfvVar2 = this.zzc;
            zzal(zzfvVar2);
            String strZzh = zzfvVar2.zzh(str);
            if (zzffVarZze != null) {
                if (!TextUtils.isEmpty(strZzh)) {
                    ArrayMap arrayMap2 = new ArrayMap();
                    arrayMap2.put("If-Modified-Since", strZzh);
                    arrayMap = arrayMap2;
                }
                zzfv zzfvVar3 = this.zzc;
                zzal(zzfvVar3);
                String strZzf = zzfvVar3.zzf(str);
                if (!TextUtils.isEmpty(strZzf)) {
                    if (arrayMap == null) {
                        arrayMap = new ArrayMap();
                    }
                    arrayMap.put("If-None-Match", strZzf);
                }
            }
            this.zzt = true;
            zzfa zzfaVar = this.zzd;
            zzal(zzfaVar);
            zzky zzkyVar = new zzky(this);
            zzfaVar.zzg();
            zzfaVar.zzW();
            Preconditions.checkNotNull(url);
            Preconditions.checkNotNull(zzkyVar);
            zzfaVar.zzt.zzaB().zzo(new zzez(zzfaVar, str, url, null, arrayMap, zzkyVar));
        } catch (MalformedURLException unused) {
            zzaA().zzd().zzc("Failed to parse config URL. Not fetching. appId", zzeu.zzn(zzhVar.zzu()), string);
        }
    }

    final void zzE(zzaw zzawVar, zzq zzqVar) {
        zzaw zzawVar2;
        List<zzac> listZzt;
        List<zzac> listZzt2;
        List<zzac> listZzt3;
        String str;
        Preconditions.checkNotNull(zzqVar);
        Preconditions.checkNotEmpty(zzqVar.zza);
        zzaB().zzg();
        zzB();
        String str2 = zzqVar.zza;
        long j = zzawVar.zzd;
        zzev zzevVarZzb = zzev.zzb(zzawVar);
        zzaB().zzg();
        zzlo.zzK((this.zzD == null || (str = this.zzE) == null || !str.equals(str2)) ? null : this.zzD, zzevVarZzb.zzd, false);
        zzaw zzawVarZza = zzevVarZzb.zza();
        zzal(this.zzi);
        if (zzli.zzA(zzawVarZza, zzqVar)) {
            if (!zzqVar.zzh) {
                zzd(zzqVar);
                return;
            }
            List list = zzqVar.zzt;
            if (list == null) {
                zzawVar2 = zzawVarZza;
            } else if (!list.contains(zzawVarZza.zza)) {
                zzaA().zzc().zzd("Dropping non-safelisted event. appId, event name, origin", str2, zzawVarZza.zza, zzawVarZza.zzc);
                return;
            } else {
                Bundle bundleZzc = zzawVarZza.zzb.zzc();
                bundleZzc.putLong("ga_safelisted", 1L);
                zzawVar2 = new zzaw(zzawVarZza.zza, new zzau(bundleZzc), zzawVarZza.zzc, zzawVarZza.zzd);
            }
            zzam zzamVar = this.zze;
            zzal(zzamVar);
            zzamVar.zzw();
            try {
                zzam zzamVar2 = this.zze;
                zzal(zzamVar2);
                Preconditions.checkNotEmpty(str2);
                zzamVar2.zzg();
                zzamVar2.zzW();
                if (j < 0) {
                    zzamVar2.zzt.zzaA().zzk().zzc("Invalid time querying timed out conditional properties", zzeu.zzn(str2), Long.valueOf(j));
                    listZzt = Collections.emptyList();
                } else {
                    listZzt = zzamVar2.zzt("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
                }
                for (zzac zzacVar : listZzt) {
                    if (zzacVar != null) {
                        zzaA().zzj().zzd("User property timed out", zzacVar.zza, this.zzn.zzj().zzf(zzacVar.zzc.zzb), zzacVar.zzc.zza());
                        zzaw zzawVar3 = zzacVar.zzg;
                        if (zzawVar3 != null) {
                            zzY(new zzaw(zzawVar3, j), zzqVar);
                        }
                        zzam zzamVar3 = this.zze;
                        zzal(zzamVar3);
                        zzamVar3.zza(str2, zzacVar.zzc.zzb);
                    }
                }
                zzam zzamVar4 = this.zze;
                zzal(zzamVar4);
                Preconditions.checkNotEmpty(str2);
                zzamVar4.zzg();
                zzamVar4.zzW();
                if (j < 0) {
                    zzamVar4.zzt.zzaA().zzk().zzc("Invalid time querying expired conditional properties", zzeu.zzn(str2), Long.valueOf(j));
                    listZzt2 = Collections.emptyList();
                } else {
                    listZzt2 = zzamVar4.zzt("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(listZzt2.size());
                for (zzac zzacVar2 : listZzt2) {
                    if (zzacVar2 != null) {
                        zzaA().zzj().zzd("User property expired", zzacVar2.zza, this.zzn.zzj().zzf(zzacVar2.zzc.zzb), zzacVar2.zzc.zza());
                        zzam zzamVar5 = this.zze;
                        zzal(zzamVar5);
                        zzamVar5.zzA(str2, zzacVar2.zzc.zzb);
                        zzaw zzawVar4 = zzacVar2.zzk;
                        if (zzawVar4 != null) {
                            arrayList.add(zzawVar4);
                        }
                        zzam zzamVar6 = this.zze;
                        zzal(zzamVar6);
                        zzamVar6.zza(str2, zzacVar2.zzc.zzb);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zzY(new zzaw((zzaw) it.next(), j), zzqVar);
                }
                zzam zzamVar7 = this.zze;
                zzal(zzamVar7);
                String str3 = zzawVar2.zza;
                Preconditions.checkNotEmpty(str2);
                Preconditions.checkNotEmpty(str3);
                zzamVar7.zzg();
                zzamVar7.zzW();
                if (j < 0) {
                    zzamVar7.zzt.zzaA().zzk().zzd("Invalid time querying triggered conditional properties", zzeu.zzn(str2), zzamVar7.zzt.zzj().zzd(str3), Long.valueOf(j));
                    listZzt3 = Collections.emptyList();
                } else {
                    listZzt3 = zzamVar7.zzt("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(listZzt3.size());
                for (zzac zzacVar3 : listZzt3) {
                    if (zzacVar3 != null) {
                        zzlj zzljVar = zzacVar3.zzc;
                        zzll zzllVar = new zzll((String) Preconditions.checkNotNull(zzacVar3.zza), zzacVar3.zzb, zzljVar.zzb, j, Preconditions.checkNotNull(zzljVar.zza()));
                        zzam zzamVar8 = this.zze;
                        zzal(zzamVar8);
                        if (zzamVar8.zzL(zzllVar)) {
                            zzaA().zzj().zzd("User property triggered", zzacVar3.zza, this.zzn.zzj().zzf(zzllVar.zzc), zzllVar.zze);
                        } else {
                            zzaA().zzd().zzd("Too many active user properties, ignoring", zzeu.zzn(zzacVar3.zza), this.zzn.zzj().zzf(zzllVar.zzc), zzllVar.zze);
                        }
                        zzaw zzawVar5 = zzacVar3.zzi;
                        if (zzawVar5 != null) {
                            arrayList2.add(zzawVar5);
                        }
                        zzacVar3.zzc = new zzlj(zzllVar);
                        zzacVar3.zze = true;
                        zzam zzamVar9 = this.zze;
                        zzal(zzamVar9);
                        zzamVar9.zzK(zzacVar3);
                    }
                }
                zzY(zzawVar2, zzqVar);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    zzY(new zzaw((zzaw) it2.next(), j), zzqVar);
                }
                zzam zzamVar10 = this.zze;
                zzal(zzamVar10);
                zzamVar10.zzC();
            } finally {
                zzam zzamVar11 = this.zze;
                zzal(zzamVar11);
                zzamVar11.zzx();
            }
        }
    }

    final void zzF(zzaw zzawVar, String str) {
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        zzh zzhVarZzj = zzamVar.zzj(str);
        if (zzhVarZzj == null || TextUtils.isEmpty(zzhVarZzj.zzx())) {
            zzaA().zzc().zzb("No app data available; dropping event", str);
            return;
        }
        Boolean boolZzad = zzad(zzhVarZzj);
        if (boolZzad == null) {
            if (!"_ui".equals(zzawVar.zza)) {
                zzaA().zzk().zzb("Could not find package. appId", zzeu.zzn(str));
            }
        } else if (!boolZzad.booleanValue()) {
            zzaA().zzd().zzb("App version does not match; dropping event. appId", zzeu.zzn(str));
            return;
        }
        String strZzz = zzhVarZzj.zzz();
        String strZzx = zzhVarZzj.zzx();
        long jZzb = zzhVarZzj.zzb();
        String strZzw = zzhVarZzj.zzw();
        long jZzm = zzhVarZzj.zzm();
        long jZzj = zzhVarZzj.zzj();
        boolean zZzal = zzhVarZzj.zzal();
        String strZzy = zzhVarZzj.zzy();
        zzhVarZzj.zza();
        zzG(zzawVar, new zzq(str, strZzz, strZzx, jZzb, strZzw, jZzm, jZzj, (String) null, zZzal, false, strZzy, 0L, 0L, 0, zzhVarZzj.zzak(), false, zzhVarZzj.zzs(), zzhVarZzj.zzr(), zzhVarZzj.zzk(), zzhVarZzj.zzD(), (String) null, zzh(str).zzh(), "", (String) null, zzhVarZzj.zzan(), zzhVarZzj.zzq()));
    }

    final void zzG(zzaw zzawVar, zzq zzqVar) {
        Preconditions.checkNotEmpty(zzqVar.zza);
        zzev zzevVarZzb = zzev.zzb(zzawVar);
        zzlo zzloVarZzv = zzv();
        Bundle bundle = zzevVarZzb.zzd;
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        zzloVarZzv.zzL(bundle, zzamVar.zzi(zzqVar.zza));
        zzv().zzN(zzevVarZzb, zzg().zzd(zzqVar.zza));
        zzaw zzawVarZza = zzevVarZzb.zza();
        if ("_cmp".equals(zzawVarZza.zza) && "referrer API v2".equals(zzawVarZza.zzb.zzg("_cis"))) {
            String strZzg = zzawVarZza.zzb.zzg("gclid");
            if (!TextUtils.isEmpty(strZzg)) {
                zzW(new zzlj("_lgclid", zzawVarZza.zzd, strZzg, TtmlNode.TEXT_EMPHASIS_AUTO), zzqVar);
            }
        }
        zzE(zzawVarZza, zzqVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void zzI(java.lang.String r8, int r9, java.lang.Throwable r10, byte[] r11, java.util.Map r12) {
        /*
            Method dump skipped, instruction units count: 391
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlg.zzI(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    final void zzJ(boolean z) {
        zzag();
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x014a A[Catch: all -> 0x016a, TryCatch #1 {all -> 0x016a, blocks: (B:78:0x000d, B:79:0x000f, B:120:0x0122, B:125:0x0159, B:124:0x014a, B:86:0x0025, B:108:0x00c3, B:110:0x00d8, B:112:0x00de, B:114:0x00e9, B:113:0x00e2, B:116:0x00ed, B:117:0x00f5, B:119:0x00f7), top: B:132:0x000d, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void zzK(int r9, java.lang.Throwable r10, byte[] r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlg.zzK(int, java.lang.Throwable, byte[], java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:328:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0221 A[Catch: all -> 0x0210, TryCatch #6 {all -> 0x0210, blocks: (B:290:0x0121, B:292:0x0137, B:293:0x015e, B:295:0x017a, B:297:0x0182, B:299:0x018a, B:301:0x0192, B:303:0x01a0, B:305:0x01c7, B:307:0x01d0, B:330:0x0221, B:332:0x022c, B:336:0x0239, B:339:0x0247, B:343:0x0252, B:345:0x0255, B:324:0x01fb), top: B:476:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x027f A[Catch: all -> 0x05ad, TryCatch #3 {all -> 0x05ad, blocks: (B:347:0x0274, B:349:0x027a, B:351:0x027f, B:354:0x029e, B:357:0x02b1, B:359:0x02d8, B:362:0x02e0, B:364:0x02ef, B:399:0x03e2, B:401:0x0416, B:402:0x0419, B:404:0x0442, B:444:0x0518, B:445:0x051b, B:453:0x059c, B:406:0x0457, B:411:0x047b, B:413:0x0483, B:415:0x048d, B:419:0x04a0, B:423:0x04b3, B:427:0x04bc, B:430:0x04d5, B:435:0x04fa, B:437:0x04ff, B:439:0x0509, B:441:0x050f, B:433:0x04e6, B:420:0x04a8, B:409:0x0467, B:367:0x0302, B:369:0x032f, B:370:0x033f, B:372:0x0346, B:374:0x034c, B:376:0x0356, B:378:0x0360, B:380:0x0366, B:382:0x036c, B:383:0x0371, B:385:0x037c, B:389:0x0391, B:395:0x039b, B:396:0x03af, B:397:0x03c0, B:398:0x03d1, B:446:0x0532, B:448:0x0563, B:449:0x0566, B:450:0x057d, B:452:0x0581, B:352:0x028e), top: B:470:0x0274, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x028e A[Catch: all -> 0x05ad, TryCatch #3 {all -> 0x05ad, blocks: (B:347:0x0274, B:349:0x027a, B:351:0x027f, B:354:0x029e, B:357:0x02b1, B:359:0x02d8, B:362:0x02e0, B:364:0x02ef, B:399:0x03e2, B:401:0x0416, B:402:0x0419, B:404:0x0442, B:444:0x0518, B:445:0x051b, B:453:0x059c, B:406:0x0457, B:411:0x047b, B:413:0x0483, B:415:0x048d, B:419:0x04a0, B:423:0x04b3, B:427:0x04bc, B:430:0x04d5, B:435:0x04fa, B:437:0x04ff, B:439:0x0509, B:441:0x050f, B:433:0x04e6, B:420:0x04a8, B:409:0x0467, B:367:0x0302, B:369:0x032f, B:370:0x033f, B:372:0x0346, B:374:0x034c, B:376:0x0356, B:378:0x0360, B:380:0x0366, B:382:0x036c, B:383:0x0371, B:385:0x037c, B:389:0x0391, B:395:0x039b, B:396:0x03af, B:397:0x03c0, B:398:0x03d1, B:446:0x0532, B:448:0x0563, B:449:0x0566, B:450:0x057d, B:452:0x0581, B:352:0x028e), top: B:470:0x0274, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x029e A[Catch: all -> 0x05ad, TRY_LEAVE, TryCatch #3 {all -> 0x05ad, blocks: (B:347:0x0274, B:349:0x027a, B:351:0x027f, B:354:0x029e, B:357:0x02b1, B:359:0x02d8, B:362:0x02e0, B:364:0x02ef, B:399:0x03e2, B:401:0x0416, B:402:0x0419, B:404:0x0442, B:444:0x0518, B:445:0x051b, B:453:0x059c, B:406:0x0457, B:411:0x047b, B:413:0x0483, B:415:0x048d, B:419:0x04a0, B:423:0x04b3, B:427:0x04bc, B:430:0x04d5, B:435:0x04fa, B:437:0x04ff, B:439:0x0509, B:441:0x050f, B:433:0x04e6, B:420:0x04a8, B:409:0x0467, B:367:0x0302, B:369:0x032f, B:370:0x033f, B:372:0x0346, B:374:0x034c, B:376:0x0356, B:378:0x0360, B:380:0x0366, B:382:0x036c, B:383:0x0371, B:385:0x037c, B:389:0x0391, B:395:0x039b, B:396:0x03af, B:397:0x03c0, B:398:0x03d1, B:446:0x0532, B:448:0x0563, B:449:0x0566, B:450:0x057d, B:452:0x0581, B:352:0x028e), top: B:470:0x0274, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x057d A[Catch: all -> 0x05ad, TryCatch #3 {all -> 0x05ad, blocks: (B:347:0x0274, B:349:0x027a, B:351:0x027f, B:354:0x029e, B:357:0x02b1, B:359:0x02d8, B:362:0x02e0, B:364:0x02ef, B:399:0x03e2, B:401:0x0416, B:402:0x0419, B:404:0x0442, B:444:0x0518, B:445:0x051b, B:453:0x059c, B:406:0x0457, B:411:0x047b, B:413:0x0483, B:415:0x048d, B:419:0x04a0, B:423:0x04b3, B:427:0x04bc, B:430:0x04d5, B:435:0x04fa, B:437:0x04ff, B:439:0x0509, B:441:0x050f, B:433:0x04e6, B:420:0x04a8, B:409:0x0467, B:367:0x0302, B:369:0x032f, B:370:0x033f, B:372:0x0346, B:374:0x034c, B:376:0x0356, B:378:0x0360, B:380:0x0366, B:382:0x036c, B:383:0x0371, B:385:0x037c, B:389:0x0391, B:395:0x039b, B:396:0x03af, B:397:0x03c0, B:398:0x03d1, B:446:0x0532, B:448:0x0563, B:449:0x0566, B:450:0x057d, B:452:0x0581, B:352:0x028e), top: B:470:0x0274, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void zzL(com.google.android.gms.measurement.internal.zzq r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1468
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlg.zzL(com.google.android.gms.measurement.internal.zzq):void");
    }

    final void zzN(zzac zzacVar) {
        zzq zzqVarZzac = zzac((String) Preconditions.checkNotNull(zzacVar.zza));
        if (zzqVarZzac != null) {
            zzO(zzacVar, zzqVarZzac);
        }
    }

    final void zzO(zzac zzacVar, zzq zzqVar) {
        Preconditions.checkNotNull(zzacVar);
        Preconditions.checkNotEmpty(zzacVar.zza);
        Preconditions.checkNotNull(zzacVar.zzc);
        Preconditions.checkNotEmpty(zzacVar.zzc.zzb);
        zzaB().zzg();
        zzB();
        if (zzak(zzqVar)) {
            if (!zzqVar.zzh) {
                zzd(zzqVar);
                return;
            }
            zzam zzamVar = this.zze;
            zzal(zzamVar);
            zzamVar.zzw();
            try {
                zzd(zzqVar);
                String str = (String) Preconditions.checkNotNull(zzacVar.zza);
                zzam zzamVar2 = this.zze;
                zzal(zzamVar2);
                zzac zzacVarZzk = zzamVar2.zzk(str, zzacVar.zzc.zzb);
                if (zzacVarZzk != null) {
                    zzaA().zzc().zzc("Removing conditional user property", zzacVar.zza, this.zzn.zzj().zzf(zzacVar.zzc.zzb));
                    zzam zzamVar3 = this.zze;
                    zzal(zzamVar3);
                    zzamVar3.zza(str, zzacVar.zzc.zzb);
                    if (zzacVarZzk.zze) {
                        zzam zzamVar4 = this.zze;
                        zzal(zzamVar4);
                        zzamVar4.zzA(str, zzacVar.zzc.zzb);
                    }
                    zzaw zzawVar = zzacVar.zzk;
                    if (zzawVar != null) {
                        zzau zzauVar = zzawVar.zzb;
                        zzY((zzaw) Preconditions.checkNotNull(zzv().zzz(str, ((zzaw) Preconditions.checkNotNull(zzacVar.zzk)).zza, zzauVar != null ? zzauVar.zzc() : null, zzacVarZzk.zzb, zzacVar.zzk.zzd, true, true)), zzqVar);
                    }
                } else {
                    zzaA().zzk().zzc("Conditional user property doesn't exist", zzeu.zzn(zzacVar.zza), this.zzn.zzj().zzf(zzacVar.zzc.zzb));
                }
                zzam zzamVar5 = this.zze;
                zzal(zzamVar5);
                zzamVar5.zzC();
            } finally {
                zzam zzamVar6 = this.zze;
                zzal(zzamVar6);
                zzamVar6.zzx();
            }
        }
    }

    final void zzP(String str, zzq zzqVar) {
        zzaB().zzg();
        zzB();
        if (zzak(zzqVar)) {
            if (!zzqVar.zzh) {
                zzd(zzqVar);
                return;
            }
            if ("_npa".equals(str) && zzqVar.zzr != null) {
                zzaA().zzc().zza("Falling back to manifest metadata value for ad personalization");
                zzW(new zzlj("_npa", zzax().currentTimeMillis(), Long.valueOf(true != zzqVar.zzr.booleanValue() ? 0L : 1L), TtmlNode.TEXT_EMPHASIS_AUTO), zzqVar);
                return;
            }
            zzaA().zzc().zzb("Removing user property", this.zzn.zzj().zzf(str));
            zzam zzamVar = this.zze;
            zzal(zzamVar);
            zzamVar.zzw();
            try {
                zzd(zzqVar);
                if ("_id".equals(str)) {
                    zzam zzamVar2 = this.zze;
                    zzal(zzamVar2);
                    zzamVar2.zzA((String) Preconditions.checkNotNull(zzqVar.zza), "_lair");
                }
                zzam zzamVar3 = this.zze;
                zzal(zzamVar3);
                zzamVar3.zzA((String) Preconditions.checkNotNull(zzqVar.zza), str);
                zzam zzamVar4 = this.zze;
                zzal(zzamVar4);
                zzamVar4.zzC();
                zzaA().zzc().zzb("User property removed", this.zzn.zzj().zzf(str));
            } finally {
                zzam zzamVar5 = this.zze;
                zzal(zzamVar5);
                zzamVar5.zzx();
            }
        }
    }

    final void zzQ(zzq zzqVar) throws Throwable {
        if (this.zzy != null) {
            ArrayList arrayList = new ArrayList();
            this.zzz = arrayList;
            arrayList.addAll(this.zzy);
        }
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        String str = (String) Preconditions.checkNotNull(zzqVar.zza);
        Preconditions.checkNotEmpty(str);
        zzamVar.zzg();
        zzamVar.zzW();
        try {
            SQLiteDatabase sQLiteDatabaseZzh = zzamVar.zzh();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseZzh.delete("apps", "app_id=?", strArr);
            int iDelete2 = sQLiteDatabaseZzh.delete("events", "app_id=?", strArr);
            int iDelete3 = sQLiteDatabaseZzh.delete("user_attributes", "app_id=?", strArr);
            int iDelete4 = sQLiteDatabaseZzh.delete("conditional_properties", "app_id=?", strArr);
            int iDelete5 = sQLiteDatabaseZzh.delete("raw_events", "app_id=?", strArr);
            int iDelete6 = sQLiteDatabaseZzh.delete("raw_events_metadata", "app_id=?", strArr);
            int iDelete7 = sQLiteDatabaseZzh.delete("queue", "app_id=?", strArr);
            int iDelete8 = iDelete + iDelete2 + iDelete3 + iDelete4 + iDelete5 + iDelete6 + iDelete7 + sQLiteDatabaseZzh.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseZzh.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseZzh.delete("default_event_params", "app_id=?", strArr);
            if (iDelete8 > 0) {
                zzamVar.zzt.zzaA().zzj().zzc("Reset analytics data. app, records", str, Integer.valueOf(iDelete8));
            }
        } catch (SQLiteException e) {
            zzamVar.zzt.zzaA().zzd().zzc("Error resetting analytics data. appId, error", zzeu.zzn(str), e);
        }
        if (zzqVar.zzh) {
            zzL(zzqVar);
        }
    }

    public final void zzR(String str, zziq zziqVar) {
        zzaB().zzg();
        String str2 = this.zzE;
        if (str2 == null || str2.equals(str) || zziqVar != null) {
            this.zzE = str;
            this.zzD = zziqVar;
        }
    }

    protected final void zzS() {
        zzaB().zzg();
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        zzamVar.zzz();
        if (this.zzk.zzc.zza() == 0) {
            this.zzk.zzc.zzb(zzax().currentTimeMillis());
        }
        zzag();
    }

    final void zzT(zzac zzacVar) {
        zzq zzqVarZzac = zzac((String) Preconditions.checkNotNull(zzacVar.zza));
        if (zzqVarZzac != null) {
            zzU(zzacVar, zzqVarZzac);
        }
    }

    final void zzU(zzac zzacVar, zzq zzqVar) {
        Preconditions.checkNotNull(zzacVar);
        Preconditions.checkNotEmpty(zzacVar.zza);
        Preconditions.checkNotNull(zzacVar.zzb);
        Preconditions.checkNotNull(zzacVar.zzc);
        Preconditions.checkNotEmpty(zzacVar.zzc.zzb);
        zzaB().zzg();
        zzB();
        if (zzak(zzqVar)) {
            if (!zzqVar.zzh) {
                zzd(zzqVar);
                return;
            }
            zzac zzacVar2 = new zzac(zzacVar);
            boolean z = false;
            zzacVar2.zze = false;
            zzam zzamVar = this.zze;
            zzal(zzamVar);
            zzamVar.zzw();
            try {
                zzam zzamVar2 = this.zze;
                zzal(zzamVar2);
                zzac zzacVarZzk = zzamVar2.zzk((String) Preconditions.checkNotNull(zzacVar2.zza), zzacVar2.zzc.zzb);
                if (zzacVarZzk != null && !zzacVarZzk.zzb.equals(zzacVar2.zzb)) {
                    zzaA().zzk().zzd("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzn.zzj().zzf(zzacVar2.zzc.zzb), zzacVar2.zzb, zzacVarZzk.zzb);
                }
                if (zzacVarZzk != null && zzacVarZzk.zze) {
                    zzacVar2.zzb = zzacVarZzk.zzb;
                    zzacVar2.zzd = zzacVarZzk.zzd;
                    zzacVar2.zzh = zzacVarZzk.zzh;
                    zzacVar2.zzf = zzacVarZzk.zzf;
                    zzacVar2.zzi = zzacVarZzk.zzi;
                    zzacVar2.zze = true;
                    zzlj zzljVar = zzacVar2.zzc;
                    zzacVar2.zzc = new zzlj(zzljVar.zzb, zzacVarZzk.zzc.zzc, zzljVar.zza(), zzacVarZzk.zzc.zzf);
                } else if (TextUtils.isEmpty(zzacVar2.zzf)) {
                    zzlj zzljVar2 = zzacVar2.zzc;
                    zzacVar2.zzc = new zzlj(zzljVar2.zzb, zzacVar2.zzd, zzljVar2.zza(), zzacVar2.zzc.zzf);
                    zzacVar2.zze = true;
                    z = true;
                }
                if (zzacVar2.zze) {
                    zzlj zzljVar3 = zzacVar2.zzc;
                    zzll zzllVar = new zzll((String) Preconditions.checkNotNull(zzacVar2.zza), zzacVar2.zzb, zzljVar3.zzb, zzljVar3.zzc, Preconditions.checkNotNull(zzljVar3.zza()));
                    zzam zzamVar3 = this.zze;
                    zzal(zzamVar3);
                    if (zzamVar3.zzL(zzllVar)) {
                        zzaA().zzc().zzd("User property updated immediately", zzacVar2.zza, this.zzn.zzj().zzf(zzllVar.zzc), zzllVar.zze);
                    } else {
                        zzaA().zzd().zzd("(2)Too many active user properties, ignoring", zzeu.zzn(zzacVar2.zza), this.zzn.zzj().zzf(zzllVar.zzc), zzllVar.zze);
                    }
                    if (z && zzacVar2.zzi != null) {
                        zzY(new zzaw(zzacVar2.zzi, zzacVar2.zzd), zzqVar);
                    }
                }
                zzam zzamVar4 = this.zze;
                zzal(zzamVar4);
                if (zzamVar4.zzK(zzacVar2)) {
                    zzaA().zzc().zzd("Conditional property added", zzacVar2.zza, this.zzn.zzj().zzf(zzacVar2.zzc.zzb), zzacVar2.zzc.zza());
                } else {
                    zzaA().zzd().zzd("Too many conditional properties, ignoring", zzeu.zzn(zzacVar2.zza), this.zzn.zzj().zzf(zzacVar2.zzc.zzb), zzacVar2.zzc.zza());
                }
                zzam zzamVar5 = this.zze;
                zzal(zzamVar5);
                zzamVar5.zzC();
            } finally {
                zzam zzamVar6 = this.zze;
                zzal(zzamVar6);
                zzamVar6.zzx();
            }
        }
    }

    final void zzV(String str, zzai zzaiVar) {
        zzaB().zzg();
        zzB();
        this.zzB.put(str, zzaiVar);
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzaiVar);
        zzamVar.zzg();
        zzamVar.zzW();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", zzaiVar.zzh());
        try {
            if (zzamVar.zzh().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                zzamVar.zzt.zzaA().zzd().zzb("Failed to insert/update consent setting (got -1). appId", zzeu.zzn(str));
            }
        } catch (SQLiteException e) {
            zzamVar.zzt.zzaA().zzd().zzc("Error storing consent setting. appId, error", zzeu.zzn(str), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void zzW(com.google.android.gms.measurement.internal.zzlj r18, com.google.android.gms.measurement.internal.zzq r19) {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlg.zzW(com.google.android.gms.measurement.internal.zzlj, com.google.android.gms.measurement.internal.zzq):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:352:0x0138 A[Catch: all -> 0x0032, TryCatch #9 {all -> 0x0032, blocks: (B:293:0x0021, B:299:0x003b, B:304:0x0054, B:308:0x0066, B:312:0x0082, B:318:0x00b5, B:324:0x00ca, B:330:0x00f8, B:347:0x012e, B:348:0x0131, B:352:0x0138, B:353:0x013b, B:369:0x01a8), top: B:543:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x01a2 A[Catch: SQLiteException -> 0x0286, all -> 0x04b3, TRY_LEAVE, TryCatch #11 {all -> 0x04b3, blocks: (B:365:0x019c, B:367:0x01a2, B:373:0x01b3, B:374:0x01b9, B:375:0x01bd, B:376:0x01c8, B:378:0x01dd, B:380:0x01e3, B:381:0x01ed, B:383:0x01f3, B:387:0x01f9, B:389:0x0204, B:391:0x020a, B:392:0x0211, B:410:0x026c, B:394:0x0226, B:397:0x023b, B:403:0x0244, B:404:0x0253, B:409:0x0259, B:426:0x0292), top: B:545:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:373:0x01b3 A[Catch: SQLiteException -> 0x0286, all -> 0x04b3, TRY_ENTER, TryCatch #11 {all -> 0x04b3, blocks: (B:365:0x019c, B:367:0x01a2, B:373:0x01b3, B:374:0x01b9, B:375:0x01bd, B:376:0x01c8, B:378:0x01dd, B:380:0x01e3, B:381:0x01ed, B:383:0x01f3, B:387:0x01f9, B:389:0x0204, B:391:0x020a, B:392:0x0211, B:410:0x026c, B:394:0x0226, B:397:0x023b, B:403:0x0244, B:404:0x0253, B:409:0x0259, B:426:0x0292), top: B:545:0x0173 }] */
    /* JADX WARN: Removed duplicated region for block: B:416:0x027f A[Catch: all -> 0x0548, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0548, blocks: (B:291:0x0010, B:297:0x0035, B:301:0x004c, B:306:0x005b, B:310:0x0077, B:314:0x0096, B:321:0x00be, B:325:0x00e1, B:327:0x00f2, B:354:0x013c, B:358:0x0164, B:362:0x016c, B:429:0x02ae, B:431:0x02b4, B:433:0x02c0, B:434:0x02c4, B:436:0x02ca, B:438:0x02de, B:442:0x02e7, B:444:0x02ed, B:450:0x0312, B:447:0x0302, B:449:0x030c, B:451:0x0315, B:453:0x0330, B:457:0x033f, B:459:0x0363, B:461:0x039d, B:463:0x03a2, B:465:0x03aa, B:466:0x03ad, B:468:0x03b2, B:469:0x03b5, B:471:0x03c1, B:472:0x03d7, B:473:0x03df, B:475:0x03f0, B:477:0x0401, B:478:0x0416, B:480:0x0423, B:482:0x0438, B:484:0x0441, B:487:0x044d, B:481:0x0431, B:489:0x049c, B:416:0x027f, B:428:0x02ab, B:493:0x04b7, B:494:0x04ba, B:495:0x04bb, B:514:0x0521, B:516:0x0525, B:518:0x052b, B:520:0x0536, B:504:0x0505, B:527:0x0544, B:528:0x0547), top: B:540:0x0010, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x02b4 A[Catch: all -> 0x0548, TryCatch #4 {all -> 0x0548, blocks: (B:291:0x0010, B:297:0x0035, B:301:0x004c, B:306:0x005b, B:310:0x0077, B:314:0x0096, B:321:0x00be, B:325:0x00e1, B:327:0x00f2, B:354:0x013c, B:358:0x0164, B:362:0x016c, B:429:0x02ae, B:431:0x02b4, B:433:0x02c0, B:434:0x02c4, B:436:0x02ca, B:438:0x02de, B:442:0x02e7, B:444:0x02ed, B:450:0x0312, B:447:0x0302, B:449:0x030c, B:451:0x0315, B:453:0x0330, B:457:0x033f, B:459:0x0363, B:461:0x039d, B:463:0x03a2, B:465:0x03aa, B:466:0x03ad, B:468:0x03b2, B:469:0x03b5, B:471:0x03c1, B:472:0x03d7, B:473:0x03df, B:475:0x03f0, B:477:0x0401, B:478:0x0416, B:480:0x0423, B:482:0x0438, B:484:0x0441, B:487:0x044d, B:481:0x0431, B:489:0x049c, B:416:0x027f, B:428:0x02ab, B:493:0x04b7, B:494:0x04ba, B:495:0x04bb, B:514:0x0521, B:516:0x0525, B:518:0x052b, B:520:0x0536, B:504:0x0505, B:527:0x0544, B:528:0x0547), top: B:540:0x0010, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:493:0x04b7 A[Catch: all -> 0x0548, TryCatch #4 {all -> 0x0548, blocks: (B:291:0x0010, B:297:0x0035, B:301:0x004c, B:306:0x005b, B:310:0x0077, B:314:0x0096, B:321:0x00be, B:325:0x00e1, B:327:0x00f2, B:354:0x013c, B:358:0x0164, B:362:0x016c, B:429:0x02ae, B:431:0x02b4, B:433:0x02c0, B:434:0x02c4, B:436:0x02ca, B:438:0x02de, B:442:0x02e7, B:444:0x02ed, B:450:0x0312, B:447:0x0302, B:449:0x030c, B:451:0x0315, B:453:0x0330, B:457:0x033f, B:459:0x0363, B:461:0x039d, B:463:0x03a2, B:465:0x03aa, B:466:0x03ad, B:468:0x03b2, B:469:0x03b5, B:471:0x03c1, B:472:0x03d7, B:473:0x03df, B:475:0x03f0, B:477:0x0401, B:478:0x0416, B:480:0x0423, B:482:0x0438, B:484:0x0441, B:487:0x044d, B:481:0x0431, B:489:0x049c, B:416:0x027f, B:428:0x02ab, B:493:0x04b7, B:494:0x04ba, B:495:0x04bb, B:514:0x0521, B:516:0x0525, B:518:0x052b, B:520:0x0536, B:504:0x0505, B:527:0x0544, B:528:0x0547), top: B:540:0x0010, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:518:0x052b A[Catch: all -> 0x0548, TryCatch #4 {all -> 0x0548, blocks: (B:291:0x0010, B:297:0x0035, B:301:0x004c, B:306:0x005b, B:310:0x0077, B:314:0x0096, B:321:0x00be, B:325:0x00e1, B:327:0x00f2, B:354:0x013c, B:358:0x0164, B:362:0x016c, B:429:0x02ae, B:431:0x02b4, B:433:0x02c0, B:434:0x02c4, B:436:0x02ca, B:438:0x02de, B:442:0x02e7, B:444:0x02ed, B:450:0x0312, B:447:0x0302, B:449:0x030c, B:451:0x0315, B:453:0x0330, B:457:0x033f, B:459:0x0363, B:461:0x039d, B:463:0x03a2, B:465:0x03aa, B:466:0x03ad, B:468:0x03b2, B:469:0x03b5, B:471:0x03c1, B:472:0x03d7, B:473:0x03df, B:475:0x03f0, B:477:0x0401, B:478:0x0416, B:480:0x0423, B:482:0x0438, B:484:0x0441, B:487:0x044d, B:481:0x0431, B:489:0x049c, B:416:0x027f, B:428:0x02ab, B:493:0x04b7, B:494:0x04ba, B:495:0x04bb, B:514:0x0521, B:516:0x0525, B:518:0x052b, B:520:0x0536, B:504:0x0505, B:527:0x0544, B:528:0x0547), top: B:540:0x0010, inners: #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void zzX() {
        /*
            Method dump skipped, instruction units count: 1360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlg.zzX():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:406:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x01e5 A[Catch: all -> 0x0b13, TRY_ENTER, TryCatch #4 {all -> 0x0b13, blocks: (B:392:0x019f, B:395:0x01ae, B:397:0x01b8, B:402:0x01c4, B:454:0x0366, B:463:0x039c, B:465:0x03dc, B:467:0x03e2, B:468:0x03f9, B:472:0x040c, B:474:0x0423, B:476:0x0429, B:477:0x0440, B:482:0x046a, B:486:0x048b, B:487:0x04a2, B:490:0x04b3, B:493:0x04d0, B:494:0x04e4, B:496:0x04ee, B:498:0x04fd, B:500:0x0503, B:501:0x050c, B:502:0x051a, B:504:0x052f, B:506:0x0544, B:518:0x0571, B:519:0x0586, B:521:0x05b0, B:524:0x05c8, B:527:0x060b, B:529:0x0637, B:531:0x0676, B:532:0x067b, B:534:0x0683, B:535:0x0688, B:537:0x0690, B:538:0x0695, B:540:0x06a0, B:542:0x06ac, B:544:0x06ba, B:545:0x06bf, B:547:0x06c8, B:548:0x06cc, B:550:0x06d9, B:551:0x06de, B:553:0x0705, B:555:0x070d, B:556:0x0712, B:558:0x071a, B:559:0x071d, B:561:0x0741, B:564:0x074c, B:567:0x0754, B:568:0x076d, B:570:0x0773, B:572:0x0787, B:574:0x0793, B:576:0x07a0, B:580:0x07ba, B:581:0x07ca, B:585:0x07d3, B:586:0x07d6, B:588:0x07f4, B:590:0x07f8, B:592:0x080a, B:594:0x080e, B:596:0x0819, B:597:0x0824, B:599:0x086a, B:600:0x086f, B:602:0x0877, B:604:0x0880, B:605:0x0883, B:607:0x0890, B:609:0x08b2, B:610:0x08bf, B:611:0x08f5, B:613:0x08fd, B:615:0x0907, B:616:0x0914, B:618:0x091e, B:619:0x092b, B:620:0x0938, B:622:0x093e, B:624:0x096e, B:625:0x09b4, B:626:0x09be, B:627:0x09ca, B:629:0x09d0, B:638:0x0a1e, B:639:0x0a6c, B:641:0x0a7c, B:655:0x0ae0, B:644:0x0a94, B:646:0x0a98, B:632:0x09dc, B:634:0x0a08, B:650:0x0ab1, B:651:0x0ac8, B:654:0x0acb, B:562:0x0746, B:528:0x0629, B:515:0x0556, B:457:0x037c, B:458:0x0383, B:460:0x0389, B:462:0x0395, B:407:0x01d9, B:410:0x01e5, B:412:0x01fc, B:417:0x0215, B:424:0x0253, B:426:0x0259, B:428:0x0267, B:430:0x027c, B:433:0x0283, B:451:0x032b, B:453:0x0336, B:434:0x02b2, B:435:0x02cd, B:437:0x02d4, B:439:0x02dd, B:450:0x030f, B:449:0x02fc, B:420:0x0223, B:423:0x0249), top: B:670:0x019f, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0249 A[Catch: all -> 0x0b13, TRY_ENTER, TryCatch #4 {all -> 0x0b13, blocks: (B:392:0x019f, B:395:0x01ae, B:397:0x01b8, B:402:0x01c4, B:454:0x0366, B:463:0x039c, B:465:0x03dc, B:467:0x03e2, B:468:0x03f9, B:472:0x040c, B:474:0x0423, B:476:0x0429, B:477:0x0440, B:482:0x046a, B:486:0x048b, B:487:0x04a2, B:490:0x04b3, B:493:0x04d0, B:494:0x04e4, B:496:0x04ee, B:498:0x04fd, B:500:0x0503, B:501:0x050c, B:502:0x051a, B:504:0x052f, B:506:0x0544, B:518:0x0571, B:519:0x0586, B:521:0x05b0, B:524:0x05c8, B:527:0x060b, B:529:0x0637, B:531:0x0676, B:532:0x067b, B:534:0x0683, B:535:0x0688, B:537:0x0690, B:538:0x0695, B:540:0x06a0, B:542:0x06ac, B:544:0x06ba, B:545:0x06bf, B:547:0x06c8, B:548:0x06cc, B:550:0x06d9, B:551:0x06de, B:553:0x0705, B:555:0x070d, B:556:0x0712, B:558:0x071a, B:559:0x071d, B:561:0x0741, B:564:0x074c, B:567:0x0754, B:568:0x076d, B:570:0x0773, B:572:0x0787, B:574:0x0793, B:576:0x07a0, B:580:0x07ba, B:581:0x07ca, B:585:0x07d3, B:586:0x07d6, B:588:0x07f4, B:590:0x07f8, B:592:0x080a, B:594:0x080e, B:596:0x0819, B:597:0x0824, B:599:0x086a, B:600:0x086f, B:602:0x0877, B:604:0x0880, B:605:0x0883, B:607:0x0890, B:609:0x08b2, B:610:0x08bf, B:611:0x08f5, B:613:0x08fd, B:615:0x0907, B:616:0x0914, B:618:0x091e, B:619:0x092b, B:620:0x0938, B:622:0x093e, B:624:0x096e, B:625:0x09b4, B:626:0x09be, B:627:0x09ca, B:629:0x09d0, B:638:0x0a1e, B:639:0x0a6c, B:641:0x0a7c, B:655:0x0ae0, B:644:0x0a94, B:646:0x0a98, B:632:0x09dc, B:634:0x0a08, B:650:0x0ab1, B:651:0x0ac8, B:654:0x0acb, B:562:0x0746, B:528:0x0629, B:515:0x0556, B:457:0x037c, B:458:0x0383, B:460:0x0389, B:462:0x0395, B:407:0x01d9, B:410:0x01e5, B:412:0x01fc, B:417:0x0215, B:424:0x0253, B:426:0x0259, B:428:0x0267, B:430:0x027c, B:433:0x0283, B:451:0x032b, B:453:0x0336, B:434:0x02b2, B:435:0x02cd, B:437:0x02d4, B:439:0x02dd, B:450:0x030f, B:449:0x02fc, B:420:0x0223, B:423:0x0249), top: B:670:0x019f, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0259 A[Catch: all -> 0x0b13, TryCatch #4 {all -> 0x0b13, blocks: (B:392:0x019f, B:395:0x01ae, B:397:0x01b8, B:402:0x01c4, B:454:0x0366, B:463:0x039c, B:465:0x03dc, B:467:0x03e2, B:468:0x03f9, B:472:0x040c, B:474:0x0423, B:476:0x0429, B:477:0x0440, B:482:0x046a, B:486:0x048b, B:487:0x04a2, B:490:0x04b3, B:493:0x04d0, B:494:0x04e4, B:496:0x04ee, B:498:0x04fd, B:500:0x0503, B:501:0x050c, B:502:0x051a, B:504:0x052f, B:506:0x0544, B:518:0x0571, B:519:0x0586, B:521:0x05b0, B:524:0x05c8, B:527:0x060b, B:529:0x0637, B:531:0x0676, B:532:0x067b, B:534:0x0683, B:535:0x0688, B:537:0x0690, B:538:0x0695, B:540:0x06a0, B:542:0x06ac, B:544:0x06ba, B:545:0x06bf, B:547:0x06c8, B:548:0x06cc, B:550:0x06d9, B:551:0x06de, B:553:0x0705, B:555:0x070d, B:556:0x0712, B:558:0x071a, B:559:0x071d, B:561:0x0741, B:564:0x074c, B:567:0x0754, B:568:0x076d, B:570:0x0773, B:572:0x0787, B:574:0x0793, B:576:0x07a0, B:580:0x07ba, B:581:0x07ca, B:585:0x07d3, B:586:0x07d6, B:588:0x07f4, B:590:0x07f8, B:592:0x080a, B:594:0x080e, B:596:0x0819, B:597:0x0824, B:599:0x086a, B:600:0x086f, B:602:0x0877, B:604:0x0880, B:605:0x0883, B:607:0x0890, B:609:0x08b2, B:610:0x08bf, B:611:0x08f5, B:613:0x08fd, B:615:0x0907, B:616:0x0914, B:618:0x091e, B:619:0x092b, B:620:0x0938, B:622:0x093e, B:624:0x096e, B:625:0x09b4, B:626:0x09be, B:627:0x09ca, B:629:0x09d0, B:638:0x0a1e, B:639:0x0a6c, B:641:0x0a7c, B:655:0x0ae0, B:644:0x0a94, B:646:0x0a98, B:632:0x09dc, B:634:0x0a08, B:650:0x0ab1, B:651:0x0ac8, B:654:0x0acb, B:562:0x0746, B:528:0x0629, B:515:0x0556, B:457:0x037c, B:458:0x0383, B:460:0x0389, B:462:0x0395, B:407:0x01d9, B:410:0x01e5, B:412:0x01fc, B:417:0x0215, B:424:0x0253, B:426:0x0259, B:428:0x0267, B:430:0x027c, B:433:0x0283, B:451:0x032b, B:453:0x0336, B:434:0x02b2, B:435:0x02cd, B:437:0x02d4, B:439:0x02dd, B:450:0x030f, B:449:0x02fc, B:420:0x0223, B:423:0x0249), top: B:670:0x019f, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0336 A[Catch: all -> 0x0b13, TryCatch #4 {all -> 0x0b13, blocks: (B:392:0x019f, B:395:0x01ae, B:397:0x01b8, B:402:0x01c4, B:454:0x0366, B:463:0x039c, B:465:0x03dc, B:467:0x03e2, B:468:0x03f9, B:472:0x040c, B:474:0x0423, B:476:0x0429, B:477:0x0440, B:482:0x046a, B:486:0x048b, B:487:0x04a2, B:490:0x04b3, B:493:0x04d0, B:494:0x04e4, B:496:0x04ee, B:498:0x04fd, B:500:0x0503, B:501:0x050c, B:502:0x051a, B:504:0x052f, B:506:0x0544, B:518:0x0571, B:519:0x0586, B:521:0x05b0, B:524:0x05c8, B:527:0x060b, B:529:0x0637, B:531:0x0676, B:532:0x067b, B:534:0x0683, B:535:0x0688, B:537:0x0690, B:538:0x0695, B:540:0x06a0, B:542:0x06ac, B:544:0x06ba, B:545:0x06bf, B:547:0x06c8, B:548:0x06cc, B:550:0x06d9, B:551:0x06de, B:553:0x0705, B:555:0x070d, B:556:0x0712, B:558:0x071a, B:559:0x071d, B:561:0x0741, B:564:0x074c, B:567:0x0754, B:568:0x076d, B:570:0x0773, B:572:0x0787, B:574:0x0793, B:576:0x07a0, B:580:0x07ba, B:581:0x07ca, B:585:0x07d3, B:586:0x07d6, B:588:0x07f4, B:590:0x07f8, B:592:0x080a, B:594:0x080e, B:596:0x0819, B:597:0x0824, B:599:0x086a, B:600:0x086f, B:602:0x0877, B:604:0x0880, B:605:0x0883, B:607:0x0890, B:609:0x08b2, B:610:0x08bf, B:611:0x08f5, B:613:0x08fd, B:615:0x0907, B:616:0x0914, B:618:0x091e, B:619:0x092b, B:620:0x0938, B:622:0x093e, B:624:0x096e, B:625:0x09b4, B:626:0x09be, B:627:0x09ca, B:629:0x09d0, B:638:0x0a1e, B:639:0x0a6c, B:641:0x0a7c, B:655:0x0ae0, B:644:0x0a94, B:646:0x0a98, B:632:0x09dc, B:634:0x0a08, B:650:0x0ab1, B:651:0x0ac8, B:654:0x0acb, B:562:0x0746, B:528:0x0629, B:515:0x0556, B:457:0x037c, B:458:0x0383, B:460:0x0389, B:462:0x0395, B:407:0x01d9, B:410:0x01e5, B:412:0x01fc, B:417:0x0215, B:424:0x0253, B:426:0x0259, B:428:0x0267, B:430:0x027c, B:433:0x0283, B:451:0x032b, B:453:0x0336, B:434:0x02b2, B:435:0x02cd, B:437:0x02d4, B:439:0x02dd, B:450:0x030f, B:449:0x02fc, B:420:0x0223, B:423:0x0249), top: B:670:0x019f, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x037c A[Catch: all -> 0x0b13, TryCatch #4 {all -> 0x0b13, blocks: (B:392:0x019f, B:395:0x01ae, B:397:0x01b8, B:402:0x01c4, B:454:0x0366, B:463:0x039c, B:465:0x03dc, B:467:0x03e2, B:468:0x03f9, B:472:0x040c, B:474:0x0423, B:476:0x0429, B:477:0x0440, B:482:0x046a, B:486:0x048b, B:487:0x04a2, B:490:0x04b3, B:493:0x04d0, B:494:0x04e4, B:496:0x04ee, B:498:0x04fd, B:500:0x0503, B:501:0x050c, B:502:0x051a, B:504:0x052f, B:506:0x0544, B:518:0x0571, B:519:0x0586, B:521:0x05b0, B:524:0x05c8, B:527:0x060b, B:529:0x0637, B:531:0x0676, B:532:0x067b, B:534:0x0683, B:535:0x0688, B:537:0x0690, B:538:0x0695, B:540:0x06a0, B:542:0x06ac, B:544:0x06ba, B:545:0x06bf, B:547:0x06c8, B:548:0x06cc, B:550:0x06d9, B:551:0x06de, B:553:0x0705, B:555:0x070d, B:556:0x0712, B:558:0x071a, B:559:0x071d, B:561:0x0741, B:564:0x074c, B:567:0x0754, B:568:0x076d, B:570:0x0773, B:572:0x0787, B:574:0x0793, B:576:0x07a0, B:580:0x07ba, B:581:0x07ca, B:585:0x07d3, B:586:0x07d6, B:588:0x07f4, B:590:0x07f8, B:592:0x080a, B:594:0x080e, B:596:0x0819, B:597:0x0824, B:599:0x086a, B:600:0x086f, B:602:0x0877, B:604:0x0880, B:605:0x0883, B:607:0x0890, B:609:0x08b2, B:610:0x08bf, B:611:0x08f5, B:613:0x08fd, B:615:0x0907, B:616:0x0914, B:618:0x091e, B:619:0x092b, B:620:0x0938, B:622:0x093e, B:624:0x096e, B:625:0x09b4, B:626:0x09be, B:627:0x09ca, B:629:0x09d0, B:638:0x0a1e, B:639:0x0a6c, B:641:0x0a7c, B:655:0x0ae0, B:644:0x0a94, B:646:0x0a98, B:632:0x09dc, B:634:0x0a08, B:650:0x0ab1, B:651:0x0ac8, B:654:0x0acb, B:562:0x0746, B:528:0x0629, B:515:0x0556, B:457:0x037c, B:458:0x0383, B:460:0x0389, B:462:0x0395, B:407:0x01d9, B:410:0x01e5, B:412:0x01fc, B:417:0x0215, B:424:0x0253, B:426:0x0259, B:428:0x0267, B:430:0x027c, B:433:0x0283, B:451:0x032b, B:453:0x0336, B:434:0x02b2, B:435:0x02cd, B:437:0x02d4, B:439:0x02dd, B:450:0x030f, B:449:0x02fc, B:420:0x0223, B:423:0x0249), top: B:670:0x019f, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:465:0x03dc A[Catch: all -> 0x0b13, TryCatch #4 {all -> 0x0b13, blocks: (B:392:0x019f, B:395:0x01ae, B:397:0x01b8, B:402:0x01c4, B:454:0x0366, B:463:0x039c, B:465:0x03dc, B:467:0x03e2, B:468:0x03f9, B:472:0x040c, B:474:0x0423, B:476:0x0429, B:477:0x0440, B:482:0x046a, B:486:0x048b, B:487:0x04a2, B:490:0x04b3, B:493:0x04d0, B:494:0x04e4, B:496:0x04ee, B:498:0x04fd, B:500:0x0503, B:501:0x050c, B:502:0x051a, B:504:0x052f, B:506:0x0544, B:518:0x0571, B:519:0x0586, B:521:0x05b0, B:524:0x05c8, B:527:0x060b, B:529:0x0637, B:531:0x0676, B:532:0x067b, B:534:0x0683, B:535:0x0688, B:537:0x0690, B:538:0x0695, B:540:0x06a0, B:542:0x06ac, B:544:0x06ba, B:545:0x06bf, B:547:0x06c8, B:548:0x06cc, B:550:0x06d9, B:551:0x06de, B:553:0x0705, B:555:0x070d, B:556:0x0712, B:558:0x071a, B:559:0x071d, B:561:0x0741, B:564:0x074c, B:567:0x0754, B:568:0x076d, B:570:0x0773, B:572:0x0787, B:574:0x0793, B:576:0x07a0, B:580:0x07ba, B:581:0x07ca, B:585:0x07d3, B:586:0x07d6, B:588:0x07f4, B:590:0x07f8, B:592:0x080a, B:594:0x080e, B:596:0x0819, B:597:0x0824, B:599:0x086a, B:600:0x086f, B:602:0x0877, B:604:0x0880, B:605:0x0883, B:607:0x0890, B:609:0x08b2, B:610:0x08bf, B:611:0x08f5, B:613:0x08fd, B:615:0x0907, B:616:0x0914, B:618:0x091e, B:619:0x092b, B:620:0x0938, B:622:0x093e, B:624:0x096e, B:625:0x09b4, B:626:0x09be, B:627:0x09ca, B:629:0x09d0, B:638:0x0a1e, B:639:0x0a6c, B:641:0x0a7c, B:655:0x0ae0, B:644:0x0a94, B:646:0x0a98, B:632:0x09dc, B:634:0x0a08, B:650:0x0ab1, B:651:0x0ac8, B:654:0x0acb, B:562:0x0746, B:528:0x0629, B:515:0x0556, B:457:0x037c, B:458:0x0383, B:460:0x0389, B:462:0x0395, B:407:0x01d9, B:410:0x01e5, B:412:0x01fc, B:417:0x0215, B:424:0x0253, B:426:0x0259, B:428:0x0267, B:430:0x027c, B:433:0x0283, B:451:0x032b, B:453:0x0336, B:434:0x02b2, B:435:0x02cd, B:437:0x02d4, B:439:0x02dd, B:450:0x030f, B:449:0x02fc, B:420:0x0223, B:423:0x0249), top: B:670:0x019f, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:471:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x07d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void zzY(com.google.android.gms.measurement.internal.zzaw r35, com.google.android.gms.measurement.internal.zzq r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2850
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzlg.zzY(com.google.android.gms.measurement.internal.zzaw, com.google.android.gms.measurement.internal.zzq):void");
    }

    final boolean zzZ() {
        zzaB().zzg();
        FileLock fileLock = this.zzw;
        if (fileLock != null && fileLock.isValid()) {
            zzaA().zzj().zza("Storage concurrent access okay");
            return true;
        }
        this.zze.zzt.zzf();
        try {
            FileChannel channel = new RandomAccessFile(new File(this.zzn.zzaw().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.zzx = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.zzw = fileLockTryLock;
            if (fileLockTryLock != null) {
                zzaA().zzj().zza("Storage concurrent access okay");
                return true;
            }
            zzaA().zzd().zza("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            zzaA().zzd().zzb("Failed to acquire storage lock", e);
            return false;
        } catch (IOException e2) {
            zzaA().zzd().zzb("Failed to access storage lock file", e2);
            return false;
        } catch (OverlappingFileLockException e3) {
            zzaA().zzk().zzb("Storage lock already acquired", e3);
            return false;
        }
    }

    final long zza() {
        long jCurrentTimeMillis = zzax().currentTimeMillis();
        zzka zzkaVar = this.zzk;
        zzkaVar.zzW();
        zzkaVar.zzg();
        long jZza = zzkaVar.zze.zza();
        if (jZza == 0) {
            jZza = ((long) zzkaVar.zzt.zzv().zzG().nextInt(86400000)) + 1;
            zzkaVar.zze.zzb(jZza);
        }
        return ((((jCurrentTimeMillis + jZza) / 1000) / 60) / 60) / 24;
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final zzeu zzaA() {
        return ((zzge) Preconditions.checkNotNull(this.zzn)).zzaA();
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final zzgb zzaB() {
        return ((zzge) Preconditions.checkNotNull(this.zzn)).zzaB();
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final Context zzaw() {
        return this.zzn.zzaw();
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final Clock zzax() {
        return ((zzge) Preconditions.checkNotNull(this.zzn)).zzax();
    }

    final zzh zzd(zzq zzqVar) {
        zzaB().zzg();
        zzB();
        Preconditions.checkNotNull(zzqVar);
        Preconditions.checkNotEmpty(zzqVar.zza);
        if (!zzqVar.zzw.isEmpty()) {
            this.zzC.put(zzqVar.zza, new zzlf(this, zzqVar.zzw));
        }
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        zzh zzhVarZzj = zzamVar.zzj(zzqVar.zza);
        zzai zzaiVarZzc = zzh(zzqVar.zza).zzc(zzai.zzb(zzqVar.zzv));
        String strZzf = zzaiVarZzc.zzi(zzah.AD_STORAGE) ? this.zzk.zzf(zzqVar.zza, zzqVar.zzo) : "";
        if (zzhVarZzj == null) {
            zzh zzhVar = new zzh(this.zzn, zzqVar.zza);
            if (zzaiVarZzc.zzi(zzah.ANALYTICS_STORAGE)) {
                zzhVar.zzI(zzw(zzaiVarZzc));
            }
            if (zzaiVarZzc.zzi(zzah.AD_STORAGE)) {
                zzhVar.zzaf(strZzf);
            }
            zzhVarZzj = zzhVar;
        } else if (zzaiVarZzc.zzi(zzah.AD_STORAGE) && strZzf != null && !strZzf.equals(zzhVarZzj.zzB())) {
            zzhVarZzj.zzaf(strZzf);
            if (zzqVar.zzo && !"00000000-0000-0000-0000-000000000000".equals(this.zzk.zzd(zzqVar.zza, zzaiVarZzc).first)) {
                zzhVarZzj.zzI(zzw(zzaiVarZzc));
                zzam zzamVar2 = this.zze;
                zzal(zzamVar2);
                if (zzamVar2.zzp(zzqVar.zza, "_id") != null) {
                    zzam zzamVar3 = this.zze;
                    zzal(zzamVar3);
                    if (zzamVar3.zzp(zzqVar.zza, "_lair") == null) {
                        zzll zzllVar = new zzll(zzqVar.zza, TtmlNode.TEXT_EMPHASIS_AUTO, "_lair", zzax().currentTimeMillis(), 1L);
                        zzam zzamVar4 = this.zze;
                        zzal(zzamVar4);
                        zzamVar4.zzL(zzllVar);
                    }
                }
            }
        } else if (TextUtils.isEmpty(zzhVarZzj.zzv()) && zzaiVarZzc.zzi(zzah.ANALYTICS_STORAGE)) {
            zzhVarZzj.zzI(zzw(zzaiVarZzc));
        }
        zzhVarZzj.zzX(zzqVar.zzb);
        zzhVarZzj.zzG(zzqVar.zzq);
        if (!TextUtils.isEmpty(zzqVar.zzk)) {
            zzhVarZzj.zzW(zzqVar.zzk);
        }
        long j = zzqVar.zze;
        if (j != 0) {
            zzhVarZzj.zzY(j);
        }
        if (!TextUtils.isEmpty(zzqVar.zzc)) {
            zzhVarZzj.zzK(zzqVar.zzc);
        }
        zzhVarZzj.zzL(zzqVar.zzj);
        String str = zzqVar.zzd;
        if (str != null) {
            zzhVarZzj.zzJ(str);
        }
        zzhVarZzj.zzT(zzqVar.zzf);
        zzhVarZzj.zzad(zzqVar.zzh);
        if (!TextUtils.isEmpty(zzqVar.zzg)) {
            zzhVarZzj.zzZ(zzqVar.zzg);
        }
        zzhVarZzj.zzH(zzqVar.zzo);
        zzhVarZzj.zzae(zzqVar.zzr);
        zzhVarZzj.zzU(zzqVar.zzs);
        zzqr.zzc();
        if (zzg().zzs(null, zzeh.zzam) || zzg().zzs(zzqVar.zza, zzeh.zzao)) {
            zzhVarZzj.zzah(zzqVar.zzx);
        }
        zzop.zzc();
        if (zzg().zzs(null, zzeh.zzal)) {
            zzhVarZzj.zzag(zzqVar.zzt);
        } else {
            zzop.zzc();
            if (zzg().zzs(null, zzeh.zzak)) {
                zzhVarZzj.zzag(null);
            }
        }
        zzra.zzc();
        if (zzg().zzs(null, zzeh.zzaq)) {
            zzhVarZzj.zzai(zzqVar.zzy);
        }
        zzpw.zzc();
        if (zzg().zzs(null, zzeh.zzaE)) {
            zzhVarZzj.zzaj(zzqVar.zzz);
        }
        if (zzhVarZzj.zzam()) {
            zzam zzamVar5 = this.zze;
            zzal(zzamVar5);
            zzamVar5.zzD(zzhVarZzj);
        }
        return zzhVarZzj;
    }

    public final zzaa zzf() {
        zzaa zzaaVar = this.zzh;
        zzal(zzaaVar);
        return zzaaVar;
    }

    public final zzag zzg() {
        return ((zzge) Preconditions.checkNotNull(this.zzn)).zzf();
    }

    final zzai zzh(String str) {
        String string;
        zzai zzaiVar = zzai.zza;
        zzaB().zzg();
        zzB();
        zzai zzaiVar2 = (zzai) this.zzB.get(str);
        if (zzaiVar2 != null) {
            return zzaiVar2;
        }
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        Preconditions.checkNotNull(str);
        zzamVar.zzg();
        zzamVar.zzW();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = zzamVar.zzh().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursorRawQuery.moveToFirst()) {
                    string = cursorRawQuery.getString(0);
                } else {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    string = "G1";
                }
                zzai zzaiVarZzb = zzai.zzb(string);
                zzV(str, zzaiVarZzb);
                return zzaiVarZzb;
            } catch (SQLiteException e) {
                zzamVar.zzt.zzaA().zzd().zzc("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e);
                throw e;
            }
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    public final zzam zzi() {
        zzam zzamVar = this.zze;
        zzal(zzamVar);
        return zzamVar;
    }

    public final zzep zzj() {
        return this.zzn.zzj();
    }

    public final zzfa zzl() {
        zzfa zzfaVar = this.zzd;
        zzal(zzfaVar);
        return zzfaVar;
    }

    public final zzfc zzm() {
        zzfc zzfcVar = this.zzf;
        if (zzfcVar != null) {
            return zzfcVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final zzfv zzo() {
        zzfv zzfvVar = this.zzc;
        zzal(zzfvVar);
        return zzfvVar;
    }

    public final zzio zzr() {
        zzio zzioVar = this.zzj;
        zzal(zzioVar);
        return zzioVar;
    }

    public final zzli zzu() {
        zzli zzliVar = this.zzi;
        zzal(zzliVar);
        return zzliVar;
    }

    public final zzlo zzv() {
        return ((zzge) Preconditions.checkNotNull(this.zzn)).zzv();
    }

    final String zzw(zzai zzaiVar) {
        if (!zzaiVar.zzi(zzah.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        zzv().zzG().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final String zzx(zzq zzqVar) {
        try {
            return (String) zzaB().zzh(new zzkz(this, zzqVar)).get(HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            zzaA().zzd().zzc("Failed to get app instance id. appId", zzeu.zzn(zzqVar.zza), e);
            return null;
        }
    }

    final void zzz(Runnable runnable) {
        zzaB().zzg();
        if (this.zzq == null) {
            this.zzq = new ArrayList();
        }
        this.zzq.add(runnable);
    }

    public final zzka zzs() {
        return this.zzk;
    }

    final zzge zzq() {
        return this.zzn;
    }

    @Override // com.google.android.gms.measurement.internal.zzgz
    public final zzab zzay() {
        throw null;
    }

    final void zzM() {
        this.zzr++;
    }

    final void zzH() {
        this.zzs++;
    }
}
