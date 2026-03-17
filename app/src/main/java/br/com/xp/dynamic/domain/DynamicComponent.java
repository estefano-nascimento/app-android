package br.com.xp.dynamic.domain;

import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.AccountItemVO;
import br.com.xp.dynamic.data.model.AssetCardVO;
import br.com.xp.dynamic.data.model.CallToActionVO;
import br.com.xp.dynamic.data.model.CardVO;
import br.com.xp.dynamic.data.model.CircleChartOrderVO;
import br.com.xp.dynamic.data.model.CircleChartVO;
import br.com.xp.dynamic.data.model.DisclaimerVO;
import br.com.xp.dynamic.data.model.DoubleRightItemVO;
import br.com.xp.dynamic.data.model.EmptyStateActionVO;
import br.com.xp.dynamic.data.model.EmptyStateIconVO;
import br.com.xp.dynamic.data.model.ExpandableVO;
import br.com.xp.dynamic.data.model.HeaderStatisticsVO;
import br.com.xp.dynamic.data.model.HomeItemVO;
import br.com.xp.dynamic.data.model.HomeUpdatedAtVO;
import br.com.xp.dynamic.data.model.InfoButtonVO;
import br.com.xp.dynamic.data.model.LineChartEmptyVO;
import br.com.xp.dynamic.data.model.LineChartErrorVO;
import br.com.xp.dynamic.data.model.LineChartVO;
import br.com.xp.dynamic.data.model.LinkButtonVO;
import br.com.xp.dynamic.data.model.LinkedAccountItemVO;
import br.com.xp.dynamic.data.model.OffshoreItemVO;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import br.com.xp.dynamic.data.model.PlaceHolderVO;
import br.com.xp.dynamic.data.model.PositionVO;
import br.com.xp.dynamic.data.model.ProductCircleChartVO;
import br.com.xp.dynamic.data.model.ProductDetailDisclaimerVO;
import br.com.xp.dynamic.data.model.ProductDetailHeaderVO;
import br.com.xp.dynamic.data.model.ProductDetailItemVO;
import br.com.xp.dynamic.data.model.ProductDetailMultipleDisclaimerVO;
import br.com.xp.dynamic.data.model.ProductDetailOrdersVO;
import br.com.xp.dynamic.data.model.ProductDetailPreviewVO;
import br.com.xp.dynamic.data.model.ProductDetailRiskGeniusDisclaimerVo;
import br.com.xp.dynamic.data.model.ProductDetailSectionHeaderVO;
import br.com.xp.dynamic.data.model.ProductDetailTextVO;
import br.com.xp.dynamic.data.model.ProductDownloadsVO;
import br.com.xp.dynamic.data.model.ProductHeaderDescriptionVO;
import br.com.xp.dynamic.data.model.ProductSectionVO;
import br.com.xp.dynamic.data.model.SimpleHeaderVO;
import br.com.xp.dynamic.data.model.SimplePieChartItemVO;
import br.com.xp.dynamic.data.model.StackDoubleItemVO;
import br.com.xp.dynamic.data.model.StackHeaderItemVO;
import br.com.xp.dynamic.data.model.StackItemVO;
import br.com.xp.dynamic.data.model.StatisticsVO;
import br.com.xp.dynamic.data.model.TagItemVO;
import br.com.xp.dynamic.data.model.TitleSeparatorVO;
import br.com.xp.dynamic.data.model.ValueAccountItemVO;
import br.com.xp.dynamic.data.model.WealthBarChartVO;
import br.com.xp.dynamic.data.model.WealthLineChartVO;
import br.com.xp.dynamic.data.model.WealthPreviewVO;
import br.com.xp.dynamic.data.model.WealthProductHeaderVO;
import br.com.xp.dynamic.data.model.WithdrawalItemVO;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0003\b\u0085\u0001\b\u0086\u0001\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B?\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001"}, d2 = {"Lbr/com/xp/dynamic/domain/DynamicComponent;", "", "", "componentName", "", "type", "textStyle", TtmlNode.ATTR_TTS_COLOR, "Lkotlin/reflect/KClass;", "objectType", "<init>", "(Ljava/lang/String;ILjava/lang/String;IILjava/lang/Integer;Lkotlin/reflect/KClass;)V", "Ljava/lang/String;", "getComponentName", "()Ljava/lang/String;", "I", "getType", "()I", "getTextStyle", "Ljava/lang/Integer;", "getColor", "()Ljava/lang/Integer;", "Lkotlin/reflect/KClass;", "getObjectType", "()Lkotlin/reflect/KClass;", "Companion", "H1DARK", "H2DARK", "H3DARK", "H4DARK", "H5DARK", "H6DARK", "H1GREYDARK", "H2GREYDARK", "H3GREYDARK", "H4GREYDARK", "H5GREYDARK", "H6GREYDARK", "H1LIGTH", "H2LIGTH", "H3LIGTH", "H4LIGTH", "H5LIGTH", "H6LIGTH", "H1GREYLIGTH", "H2GREYLIGTH", "H3GREYLIGHT", "H4GREYLIGTH", "H5GREYLIGTH", "H6GREYLIGTH", "DOWNLOADBUTTONDARK", "DOWNLOADBUTTONLIGTH", "ITEMDARK", "ITEMLIGTH", "ITEMDOWNLOADDARK", "ITEMDOWNLOADLIGTH", "HOMELINECHART", "HOMELINECHARTEMPTY", "HOMELINECHARTERROR", "HOMEITEM", "HOMEPOSITION", "HOMEUPDATEDAT", "OPTIONPREVIEW", "PORTFOLIOCIRCLECHARTBIG", "PORTFOLIOCIRCLECHART", "ACCOUNTITEM", "VALUEACCOUNTITEM", "VALUELINKEDACCOUNTITEM", "SIMPLEITEM", "UNDERLINEBUTTON", "EXPANDABLEITEM", "EXPANDABLECHILD", "H3DARKBOLD", "H4DARKBULLET", "PRODUCTDETAILPREVIEW", "PRODUCTDETAILITEM", "HOMETED", "WITHDRAWALITEM", "SIMPLEPIECHART", "SIMPLEPIECHARTERROR", "TAGITEM", "WEALTHLINECHART", "WEALTHBARCHART", "OPTIONFILTER", "STACKDOUBLEITEM", "DOUBLERIGHTITEM", "SELECTABLETEXTVIEW", "PRODUCTCIRCLECHART", "PRODUCTHEADERDESCRIPTION", "DISCLAIMER", "ASSETCARDFUNDS", "ASSETCARDFIXEDINCOME", "ASSETCARDTREASURY", "ASSETCARDPRIVATEPENSION", "ASSETCARDCOE", "NEWS", "CHECKMARKITEM", "SINGLECHECK", "MULTICHECK", "CURRENCYTEXTINPUT", "FEEDITEM", "FEEDHEADER", "VIDEOCONTENT", "FEEDWARNING", "EXCHANGEITEM", "OPTIONPREVIEWWITHBUTTON", "WATCHLISTEMPTYSTATE", "SIMPLELINEARHORIZONTAL", "INSIGHTHEADER", "INSIGHTITEM", "INSIGHTICONITEM", "STACKITEM", "PORTFOLIOCIRCLECHARTWITHORDER", "HEADERITEM", "HEADERSTATISTICS", "STATISTICS", "WEALTHPRODUCTHEADER", "ASSETCARD", "PRODUCTSECTION", "SIMPLEVERTICALITEM", "SIMPLEHEADERITEM", "CENTERVALUEHEADERITEM", "WEALTHBARCHARTV2", "OFFSHOREITEM", "SIMPLEVERTICALOPTIONITEM", "LINKBUTTON", "PRODUCTDETAILSECTIONHEADER", "PRODUCTDETAILHEADER", "PRODUCTDETAILDISCLAIMER", "PRODUCTDETAILORDERS", "PRODUCTDETAILTEXT", "PRODUCTDOWNLOADS", "PRODUCTDETAILMULTIPLEDISCLAIMER", "PLACEHOLDER", "BOOKTRADINGITEM", "INFOBUTTON", "RISKGENIUS", "SIMPLEHEADER", "EMPTYSTATEACTION", "EMPTYSTATEICON", "TITLESEPARATOR", "CALLTOACTION"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicComponent extends Enum<DynamicComponent> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DynamicComponent[] $VALUES;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Integer color;
    private final String componentName;
    private final KClass<?> objectType;
    private final int textStyle;
    private final int type;
    public static final DynamicComponent H1DARK = new DynamicComponent("H1DARK", 0, "H1Dark", 1, R.style.IsEnabledMessage, null, null, 24, null);
    public static final DynamicComponent H2DARK = new DynamicComponent("H2DARK", 1, "H2Dark", 2, R.style.ColorUtils, null, null, 24, null);
    public static final DynamicComponent H3DARK = new DynamicComponent("H3DARK", 2, "H3Dark", 3, R.style.IsEnabledMessageCompanion, null, null, 24, null);
    public static final DynamicComponent H4DARK = new DynamicComponent("H4DARK", 3, "H4Dark", 4, R.style.ColorUtilsCompanion, null, null, 24, null);
    public static final DynamicComponent H5DARK = new DynamicComponent("H5DARK", 4, "H5Dark", 5, R.style.WakelockPlusApiCompanion, null, null, 24, null);
    public static final DynamicComponent H6DARK = new DynamicComponent("H6DARK", 5, "H6Dark", 6, R.style.Messages_gKt, null, null, 24, null);
    public static final DynamicComponent H1GREYDARK = new DynamicComponent("H1GREYDARK", 6, "H1GreyDark", 7, R.style.IsEnabledMessage, Integer.valueOf(R.color.ToggleMessage), null, 16, null);
    public static final DynamicComponent H2GREYDARK = new DynamicComponent("H2GREYDARK", 7, "H2GreyDark", 8, R.style.ColorUtils, Integer.valueOf(R.color.ToggleMessage), null, 16, null);
    public static final DynamicComponent H3GREYDARK = new DynamicComponent("H3GREYDARK", 8, "H3GreyDark", 9, R.style.IsEnabledMessageCompanion, Integer.valueOf(R.color.ToggleMessage), null, 16, null);
    public static final DynamicComponent H4GREYDARK = new DynamicComponent("H4GREYDARK", 9, "H4GreyDark", 10, R.style.ColorUtilsCompanion, Integer.valueOf(R.color.ToggleMessage), null, 16, null);
    public static final DynamicComponent H5GREYDARK = new DynamicComponent("H5GREYDARK", 10, "H5GreyDark", 11, R.style.WakelockPlusApiCompanion, Integer.valueOf(R.color.ToggleMessage), null, 16, null);
    public static final DynamicComponent H6GREYDARK = new DynamicComponent("H6GREYDARK", 11, "H6GreyDark", 12, R.style.Messages_gKt, Integer.valueOf(R.color.ToggleMessage), null, 16, null);
    public static final DynamicComponent H1LIGTH = new DynamicComponent("H1LIGTH", 12, "H1Ligth", 13, R.style.IsEnabledMessage, Integer.valueOf(R.color.WakelockPlusApiCodec), null, 16, null);
    public static final DynamicComponent H2LIGTH = new DynamicComponent("H2LIGTH", 13, "H2Ligth", 14, R.style.ColorUtils, Integer.valueOf(R.color.WakelockPlusApiCodec), null, 16, null);
    public static final DynamicComponent H3LIGTH = new DynamicComponent("H3LIGTH", 14, "H3Ligth", 15, R.style.IsEnabledMessageCompanion, Integer.valueOf(R.color.WakelockPlusApiCodec), null, 16, null);
    public static final DynamicComponent H4LIGTH = new DynamicComponent("H4LIGTH", 15, "H4Ligth", 16, R.style.ColorUtilsCompanion, Integer.valueOf(R.color.WakelockPlusApiCodec), null, 16, null);
    public static final DynamicComponent H5LIGTH = new DynamicComponent("H5LIGTH", 16, "H5Ligth", 17, R.style.WakelockPlusApiCompanion, Integer.valueOf(R.color.WakelockPlusApiCodec), null, 16, null);
    public static final DynamicComponent H6LIGTH = new DynamicComponent("H6LIGTH", 17, "H6Ligth", 18, R.style.Messages_gKt, Integer.valueOf(R.color.WakelockPlusApiCodec), null, 16, null);
    public static final DynamicComponent H1GREYLIGTH = new DynamicComponent("H1GREYLIGTH", 18, "H1GreyLigth", 19, R.style.IsEnabledMessage, Integer.valueOf(R.color.IsEnabledMessageCompanion), null, 16, null);
    public static final DynamicComponent H2GREYLIGTH = new DynamicComponent("H2GREYLIGTH", 19, "H2GreyLigth", 20, R.style.ColorUtils, Integer.valueOf(R.color.IsEnabledMessageCompanion), null, 16, null);
    public static final DynamicComponent H3GREYLIGHT = new DynamicComponent("H3GREYLIGHT", 20, "H3GreyLigth", 21, R.style.IsEnabledMessageCompanion, Integer.valueOf(R.color.IsEnabledMessageCompanion), null, 16, null);
    public static final DynamicComponent H4GREYLIGTH = new DynamicComponent("H4GREYLIGTH", 21, "H4GreyLigth", 22, R.style.ColorUtilsCompanion, Integer.valueOf(R.color.IsEnabledMessageCompanion), null, 16, null);
    public static final DynamicComponent H5GREYLIGTH = new DynamicComponent("H5GREYLIGTH", 22, "H5GreyLigth", 23, R.style.WakelockPlusApiCompanion, Integer.valueOf(R.color.IsEnabledMessageCompanion), null, 16, null);
    public static final DynamicComponent H6GREYLIGTH = new DynamicComponent("H6GREYLIGTH", 23, "H6GreyLigth", 24, R.style.Messages_gKt, Integer.valueOf(R.color.IsEnabledMessageCompanion), null, 16, null);
    public static final DynamicComponent DOWNLOADBUTTONDARK = new DynamicComponent("DOWNLOADBUTTONDARK", 24, "DownloadButtonDark", 25, 0, null, null, 28, null);
    public static final DynamicComponent DOWNLOADBUTTONLIGTH = new DynamicComponent("DOWNLOADBUTTONLIGTH", 25, "DownloadButtonLigth", 26, 0, null, null, 28, null);
    public static final DynamicComponent ITEMDARK = new DynamicComponent("ITEMDARK", 26, "ItemDark", 27, 0, null, null, 28, null);
    public static final DynamicComponent ITEMLIGTH = new DynamicComponent("ITEMLIGTH", 27, "ItemLigth", 28, 0, null, null, 28, null);
    public static final DynamicComponent ITEMDOWNLOADDARK = new DynamicComponent("ITEMDOWNLOADDARK", 28, "ItemDownloadDark", 29, 0, null, null, 28, null);
    public static final DynamicComponent ITEMDOWNLOADLIGTH = new DynamicComponent("ITEMDOWNLOADLIGTH", 29, "ItemDownloadLigth", 30, 0, null, null, 28, null);
    public static final DynamicComponent HOMELINECHART = new DynamicComponent("HOMELINECHART", 30, "HomeLineChart", 31, 0, null, Reflection.getOrCreateKotlinClass(LineChartVO.class), 12, null);
    public static final DynamicComponent HOMELINECHARTEMPTY = new DynamicComponent("HOMELINECHARTEMPTY", 31, "HomeLineChartEmpty", 32, 0, null, Reflection.getOrCreateKotlinClass(LineChartEmptyVO.class), 12, null);
    public static final DynamicComponent HOMELINECHARTERROR = new DynamicComponent("HOMELINECHARTERROR", 32, "HomeLineChartError", 33, 0, null, Reflection.getOrCreateKotlinClass(LineChartErrorVO.class), 12, null);
    public static final DynamicComponent HOMEITEM = new DynamicComponent("HOMEITEM", 33, "HomeItem", 34, 0, null, Reflection.getOrCreateKotlinClass(HomeItemVO.class), 12, null);
    public static final DynamicComponent HOMEPOSITION = new DynamicComponent("HOMEPOSITION", 34, "HomePosition", 35, 0, null, Reflection.getOrCreateKotlinClass(PositionVO.class), 12, null);
    public static final DynamicComponent HOMEUPDATEDAT = new DynamicComponent("HOMEUPDATEDAT", 35, "HomeUpdatedAt", 36, 0, null, Reflection.getOrCreateKotlinClass(HomeUpdatedAtVO.class), 12, null);
    public static final DynamicComponent OPTIONPREVIEW = new DynamicComponent("OPTIONPREVIEW", 36, "OptionPreview", 37, 0, null, Reflection.getOrCreateKotlinClass(WealthPreviewVO.class), 12, null);
    public static final DynamicComponent PORTFOLIOCIRCLECHARTBIG = new DynamicComponent("PORTFOLIOCIRCLECHARTBIG", 37, "PortfolioBigItem", 38, 0, null, Reflection.getOrCreateKotlinClass(CircleChartVO.class), 12, null);
    public static final DynamicComponent PORTFOLIOCIRCLECHART = new DynamicComponent("PORTFOLIOCIRCLECHART", 38, "PortfolioItem", 39, 0, null, Reflection.getOrCreateKotlinClass(CircleChartVO.class), 12, null);
    public static final DynamicComponent ACCOUNTITEM = new DynamicComponent("ACCOUNTITEM", 39, "AccountItem", 40, 0, null, Reflection.getOrCreateKotlinClass(AccountItemVO.class), 12, null);
    public static final DynamicComponent VALUEACCOUNTITEM = new DynamicComponent("VALUEACCOUNTITEM", 40, "ValueAccountItem", 41, 0, null, Reflection.getOrCreateKotlinClass(ValueAccountItemVO.class), 12, null);
    public static final DynamicComponent VALUELINKEDACCOUNTITEM = new DynamicComponent("VALUELINKEDACCOUNTITEM", 41, "ValueLinkedAccountItem", 42, 0, null, Reflection.getOrCreateKotlinClass(LinkedAccountItemVO.class), 12, null);
    public static final DynamicComponent SIMPLEITEM = new DynamicComponent("SIMPLEITEM", 42, "SimpleItem", 43, 0, null, Reflection.getOrCreateKotlinClass(String.class), 12, null);
    public static final DynamicComponent UNDERLINEBUTTON = new DynamicComponent("UNDERLINEBUTTON", 43, "UnderlineButton", 44, 0, null, Reflection.getOrCreateKotlinClass(String.class), 12, null);
    public static final DynamicComponent EXPANDABLEITEM = new DynamicComponent("EXPANDABLEITEM", 44, "ExpandableItem", 45, 0, null, Reflection.getOrCreateKotlinClass(ExpandableVO.class), 12, null);
    public static final DynamicComponent EXPANDABLECHILD = new DynamicComponent("EXPANDABLECHILD", 45, "ExpandableChild", 46, 0, null, Reflection.getOrCreateKotlinClass(ExpandableVO.class), 12, null);
    public static final DynamicComponent H3DARKBOLD = new DynamicComponent("H3DARKBOLD", 46, "H3DarkBold", 47, R.style.FlutterError, null, null, 24, null);
    public static final DynamicComponent H4DARKBULLET = new DynamicComponent("H4DARKBULLET", 47, "H4DarkBullet", 48, R.style.ColorUtilsCompanion, null, null, 24, null);
    public static final DynamicComponent PRODUCTDETAILPREVIEW = new DynamicComponent("PRODUCTDETAILPREVIEW", 48, "ProductDetailPreview", 49, 0, null, Reflection.getOrCreateKotlinClass(ProductDetailPreviewVO.class), 12, null);
    public static final DynamicComponent PRODUCTDETAILITEM = new DynamicComponent("PRODUCTDETAILITEM", 49, "ProductDetailItem", 50, 0, null, Reflection.getOrCreateKotlinClass(ProductDetailItemVO.class), 12, null);
    public static final DynamicComponent HOMETED = new DynamicComponent("HOMETED", 50, "HomeTed", 51, 0, null, null, 28, null);
    public static final DynamicComponent WITHDRAWALITEM = new DynamicComponent("WITHDRAWALITEM", 51, "WithdrawalItem", 52, 0, null, Reflection.getOrCreateKotlinClass(WithdrawalItemVO.class), 12, null);
    public static final DynamicComponent SIMPLEPIECHART = new DynamicComponent("SIMPLEPIECHART", 52, "SimplePieChart", 53, 0, null, Reflection.getOrCreateKotlinClass(SimplePieChartItemVO.class), 12, null);
    public static final DynamicComponent SIMPLEPIECHARTERROR = new DynamicComponent("SIMPLEPIECHARTERROR", 53, "SimplePieChartError", 54, 0, null, null, 28, null);
    public static final DynamicComponent TAGITEM = new DynamicComponent("TAGITEM", 54, "TagItem", 54, 0, null, Reflection.getOrCreateKotlinClass(TagItemVO.class), 12, null);
    public static final DynamicComponent WEALTHLINECHART = new DynamicComponent("WEALTHLINECHART", 55, "WealthLineChart", 55, 0, null, Reflection.getOrCreateKotlinClass(WealthLineChartVO.class), 12, null);
    public static final DynamicComponent WEALTHBARCHART = new DynamicComponent("WEALTHBARCHART", 56, "WealthBarChart", 56, 0, null, Reflection.getOrCreateKotlinClass(WealthBarChartVO.class), 12, null);
    public static final DynamicComponent OPTIONFILTER = new DynamicComponent("OPTIONFILTER", 57, "OptionFilter", 57, 0, null, Reflection.getOrCreateKotlinClass(OptionFilterVO.class), 12, null);
    public static final DynamicComponent STACKDOUBLEITEM = new DynamicComponent("STACKDOUBLEITEM", 58, "StackDoubleItem", 58, 0, null, Reflection.getOrCreateKotlinClass(StackDoubleItemVO.class), 12, null);
    public static final DynamicComponent DOUBLERIGHTITEM = new DynamicComponent("DOUBLERIGHTITEM", 59, "DoubleRightItem", 59, 0, null, Reflection.getOrCreateKotlinClass(DoubleRightItemVO.class), 12, null);
    public static final DynamicComponent SELECTABLETEXTVIEW = new DynamicComponent("SELECTABLETEXTVIEW", 60, "SelectableTextView", 60, 0, null, Reflection.getOrCreateKotlinClass(OptionFilterVO.class), 12, null);
    public static final DynamicComponent PRODUCTCIRCLECHART = new DynamicComponent("PRODUCTCIRCLECHART", 61, "ProductCircleChart", 61, 0, null, Reflection.getOrCreateKotlinClass(ProductCircleChartVO.class), 12, null);
    public static final DynamicComponent PRODUCTHEADERDESCRIPTION = new DynamicComponent("PRODUCTHEADERDESCRIPTION", 62, "ProductHeaderDescription", 62, 0, null, Reflection.getOrCreateKotlinClass(ProductHeaderDescriptionVO.class), 12, null);
    public static final DynamicComponent DISCLAIMER = new DynamicComponent("DISCLAIMER", 63, "Disclaimer", 63, 0, null, Reflection.getOrCreateKotlinClass(DisclaimerVO.class), 12, null);
    public static final DynamicComponent ASSETCARDFUNDS = new DynamicComponent("ASSETCARDFUNDS", 64, "AssetCardFunds", 64, 0, null, Reflection.getOrCreateKotlinClass(AssetCardVO.class), 12, null);
    public static final DynamicComponent ASSETCARDFIXEDINCOME = new DynamicComponent("ASSETCARDFIXEDINCOME", 65, "AssetCardFixedIncome", 65, 0, null, Reflection.getOrCreateKotlinClass(AssetCardVO.class), 12, null);
    public static final DynamicComponent ASSETCARDTREASURY = new DynamicComponent("ASSETCARDTREASURY", 66, "AssetCardTreasury", 66, 0, null, Reflection.getOrCreateKotlinClass(AssetCardVO.class), 12, null);
    public static final DynamicComponent ASSETCARDPRIVATEPENSION = new DynamicComponent("ASSETCARDPRIVATEPENSION", 67, "AssetCardPrivatePension", 67, 0, null, Reflection.getOrCreateKotlinClass(AssetCardVO.class), 12, null);
    public static final DynamicComponent ASSETCARDCOE = new DynamicComponent("ASSETCARDCOE", 68, "AssetCardCOE", 68, 0, null, Reflection.getOrCreateKotlinClass(AssetCardVO.class), 12, null);
    public static final DynamicComponent NEWS = new DynamicComponent("NEWS", 69, "News", 69, 0, null, null, 28, null);
    public static final DynamicComponent CHECKMARKITEM = new DynamicComponent("CHECKMARKITEM", 70, "CheckMarkItem", 70, 0, null, null, 28, null);
    public static final DynamicComponent SINGLECHECK = new DynamicComponent("SINGLECHECK", 71, "SingleCheck", 71, 0, null, null, 28, null);
    public static final DynamicComponent MULTICHECK = new DynamicComponent("MULTICHECK", 72, "MultiCheck", 72, 0, null, null, 28, null);
    public static final DynamicComponent CURRENCYTEXTINPUT = new DynamicComponent("CURRENCYTEXTINPUT", 73, "CurrencyTextInput", 73, 0, null, null, 28, null);
    public static final DynamicComponent FEEDITEM = new DynamicComponent("FEEDITEM", 74, "FeedItem", 74, 0, null, null, 28, null);
    public static final DynamicComponent FEEDHEADER = new DynamicComponent("FEEDHEADER", 75, "FeedHeader", 75, 0, null, null, 28, null);
    public static final DynamicComponent VIDEOCONTENT = new DynamicComponent("VIDEOCONTENT", 76, "VideoContent", 76, 0, null, null, 28, null);
    public static final DynamicComponent FEEDWARNING = new DynamicComponent("FEEDWARNING", 77, "FeedWarning", 77, 0, null, null, 28, null);
    public static final DynamicComponent EXCHANGEITEM = new DynamicComponent("EXCHANGEITEM", 78, "ExchangeItem", 78, 0, null, null, 28, null);
    public static final DynamicComponent OPTIONPREVIEWWITHBUTTON = new DynamicComponent("OPTIONPREVIEWWITHBUTTON", 79, "OptionPreviewWithButton", 79, 0, null, null, 28, null);
    public static final DynamicComponent WATCHLISTEMPTYSTATE = new DynamicComponent("WATCHLISTEMPTYSTATE", 80, "WatchListEmptyState", 80, 0, null, null, 28, null);
    public static final DynamicComponent SIMPLELINEARHORIZONTAL = new DynamicComponent("SIMPLELINEARHORIZONTAL", 81, "SimpleLinearHorizontal", 81, 0, null, null, 28, null);
    public static final DynamicComponent INSIGHTHEADER = new DynamicComponent("INSIGHTHEADER", 82, "InsightHeader", 82, 0, null, null, 28, null);
    public static final DynamicComponent INSIGHTITEM = new DynamicComponent("INSIGHTITEM", 83, "InsightItem", 83, 0, null, null, 28, null);
    public static final DynamicComponent INSIGHTICONITEM = new DynamicComponent("INSIGHTICONITEM", 84, "InsightIconItem", 84, 0, null, null, 28, null);
    public static final DynamicComponent STACKITEM = new DynamicComponent("STACKITEM", 85, "StackItem", 86, 0, null, Reflection.getOrCreateKotlinClass(StackItemVO.class), 12, null);
    public static final DynamicComponent PORTFOLIOCIRCLECHARTWITHORDER = new DynamicComponent("PORTFOLIOCIRCLECHARTWITHORDER", 86, "PortfolioCircleChartWithOrder", 87, 0, null, Reflection.getOrCreateKotlinClass(CircleChartOrderVO.class), 12, null);
    public static final DynamicComponent HEADERITEM = new DynamicComponent("HEADERITEM", 87, "HeaderItem", 88, 0, null, Reflection.getOrCreateKotlinClass(StackHeaderItemVO.class), 12, null);
    public static final DynamicComponent HEADERSTATISTICS = new DynamicComponent("HEADERSTATISTICS", 88, "HeaderStatistics", 89, 0, null, Reflection.getOrCreateKotlinClass(HeaderStatisticsVO.class), 12, null);
    public static final DynamicComponent STATISTICS = new DynamicComponent("STATISTICS", 89, "Statistics", 90, 0, null, Reflection.getOrCreateKotlinClass(StatisticsVO.class), 12, null);
    public static final DynamicComponent WEALTHPRODUCTHEADER = new DynamicComponent("WEALTHPRODUCTHEADER", 90, "WealthProductHeader", 91, 0, null, Reflection.getOrCreateKotlinClass(WealthProductHeaderVO.class), 12, null);
    public static final DynamicComponent ASSETCARD = new DynamicComponent("ASSETCARD", 91, "AssetCard", 92, 0, null, Reflection.getOrCreateKotlinClass(CardVO.class), 12, null);
    public static final DynamicComponent PRODUCTSECTION = new DynamicComponent("PRODUCTSECTION", 92, "ProductSection", 93, 0, null, Reflection.getOrCreateKotlinClass(ProductSectionVO.class), 12, null);
    public static final DynamicComponent SIMPLEVERTICALITEM = new DynamicComponent("SIMPLEVERTICALITEM", 93, "SimpleVerticalItem", 94, 0, null, null, 28, null);
    public static final DynamicComponent SIMPLEHEADERITEM = new DynamicComponent("SIMPLEHEADERITEM", 94, "SimpleHeaderItem", 95, 0, null, null, 28, null);
    public static final DynamicComponent CENTERVALUEHEADERITEM = new DynamicComponent("CENTERVALUEHEADERITEM", 95, "CenterValueHeaderItem", 96, 0, null, null, 28, null);
    public static final DynamicComponent WEALTHBARCHARTV2 = new DynamicComponent("WEALTHBARCHARTV2", 96, "WealthBarChartV2", 97, 0, null, Reflection.getOrCreateKotlinClass(WealthBarChartVO.class), 12, null);
    public static final DynamicComponent OFFSHOREITEM = new DynamicComponent("OFFSHOREITEM", 97, "OffshoreItem", 98, 0, null, Reflection.getOrCreateKotlinClass(OffshoreItemVO.class), 12, null);
    public static final DynamicComponent SIMPLEVERTICALOPTIONITEM = new DynamicComponent("SIMPLEVERTICALOPTIONITEM", 98, "SimpleVerticalOptionItem", 99, 0, null, null, 28, null);
    public static final DynamicComponent LINKBUTTON = new DynamicComponent("LINKBUTTON", 99, "LinkButton", 100, 0, null, Reflection.getOrCreateKotlinClass(LinkButtonVO.class), 12, null);
    public static final DynamicComponent PRODUCTDETAILSECTIONHEADER = new DynamicComponent("PRODUCTDETAILSECTIONHEADER", 100, "ProductDetailSectionHeader", 101, 0, null, Reflection.getOrCreateKotlinClass(ProductDetailSectionHeaderVO.class), 12, null);
    public static final DynamicComponent PRODUCTDETAILHEADER = new DynamicComponent("PRODUCTDETAILHEADER", 101, "ProductDetailHeader", 102, 0, null, Reflection.getOrCreateKotlinClass(ProductDetailHeaderVO.class), 12, null);
    public static final DynamicComponent PRODUCTDETAILDISCLAIMER = new DynamicComponent("PRODUCTDETAILDISCLAIMER", 102, "ProductDetailDisclaimer", 103, 0, null, Reflection.getOrCreateKotlinClass(ProductDetailDisclaimerVO.class), 12, null);
    public static final DynamicComponent PRODUCTDETAILORDERS = new DynamicComponent("PRODUCTDETAILORDERS", 103, "ProductDetailOrders", 104, 0, null, Reflection.getOrCreateKotlinClass(ProductDetailOrdersVO.class), 12, null);
    public static final DynamicComponent PRODUCTDETAILTEXT = new DynamicComponent("PRODUCTDETAILTEXT", 104, "ProductDetailText", 105, 0, null, Reflection.getOrCreateKotlinClass(ProductDetailTextVO.class), 12, null);
    public static final DynamicComponent PRODUCTDOWNLOADS = new DynamicComponent("PRODUCTDOWNLOADS", 105, "ProductDownloads", 106, 0, null, Reflection.getOrCreateKotlinClass(ProductDownloadsVO.class), 12, null);
    public static final DynamicComponent PRODUCTDETAILMULTIPLEDISCLAIMER = new DynamicComponent("PRODUCTDETAILMULTIPLEDISCLAIMER", 106, "ProductDetailMultipleDisclaimer", 107, 0, null, Reflection.getOrCreateKotlinClass(ProductDetailMultipleDisclaimerVO.class), 12, null);
    public static final DynamicComponent PLACEHOLDER = new DynamicComponent("PLACEHOLDER", 107, "PlaceHolder", 108, 0, null, Reflection.getOrCreateKotlinClass(PlaceHolderVO.class), 12, null);
    public static final DynamicComponent BOOKTRADINGITEM = new DynamicComponent("BOOKTRADINGITEM", 108, "BookTradingItem", 109, 0, null, null, 28, null);
    public static final DynamicComponent INFOBUTTON = new DynamicComponent("INFOBUTTON", 109, "InfoButton", 110, 0, null, Reflection.getOrCreateKotlinClass(InfoButtonVO.class), 12, null);
    public static final DynamicComponent RISKGENIUS = new DynamicComponent("RISKGENIUS", 110, "RiskGenius", 111, 0, null, Reflection.getOrCreateKotlinClass(ProductDetailRiskGeniusDisclaimerVo.class), 12, null);
    public static final DynamicComponent SIMPLEHEADER = new DynamicComponent("SIMPLEHEADER", 111, "SimpleHeader", 112, 0, null, Reflection.getOrCreateKotlinClass(SimpleHeaderVO.class), 12, null);
    public static final DynamicComponent EMPTYSTATEACTION = new DynamicComponent("EMPTYSTATEACTION", 112, "EmptyStateAction", 113, 0, null, Reflection.getOrCreateKotlinClass(EmptyStateActionVO.class), 12, null);
    public static final DynamicComponent EMPTYSTATEICON = new DynamicComponent("EMPTYSTATEICON", 113, "EmptyStateIcon", 114, 0, null, Reflection.getOrCreateKotlinClass(EmptyStateIconVO.class), 12, null);
    public static final DynamicComponent TITLESEPARATOR = new DynamicComponent("TITLESEPARATOR", 114, "TitleSeparator", 115, 0, null, Reflection.getOrCreateKotlinClass(TitleSeparatorVO.class), 12, null);
    public static final DynamicComponent CALLTOACTION = new DynamicComponent("CALLTOACTION", 115, "CallToAction", 118, 0, null, Reflection.getOrCreateKotlinClass(CallToActionVO.class), 12, null);

    private DynamicComponent(String str, int i, String str2, int i2, int i3, Integer num, KClass kClass) {
        super(str, i);
        this.componentName = str2;
        this.type = i2;
        this.textStyle = i3;
        this.color = num;
        this.objectType = kClass;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ DynamicComponent(String str, int i, String str2, int i2, int i3, Integer num, KClass kClass, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        int i5;
        Integer num2;
        if ((i4 & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 3;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            int i8 = i6 % 2 != 0 ? 1 : 0;
            int i9 = i7 + 115;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            i5 = i8;
        } else {
            i5 = i3;
        }
        if ((i4 & 8) != 0) {
            int i12 = IsEnabledMessageCompanion + 31;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 24 / 0;
            }
            int i14 = 2 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        this(str, i, str2, i2, i5, num2, (i4 & 16) != 0 ? Reflection.getOrCreateKotlinClass(String.class) : kClass);
    }

    static {
        DynamicComponent[] dynamicComponentArr$values = $values();
        $VALUES = dynamicComponentArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicComponentArr$values);
        INSTANCE = new Companion(null);
        int i = ColorUtils + 119;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 96 / 0;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/domain/DynamicComponent$Companion;", "", "<init>", "()V", "", "name", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "getDynamicComponentByName", "(Ljava/lang/String;)Lbr/com/xp/dynamic/domain/DynamicComponent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public final DynamicComponent getDynamicComponentByName(String name) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 77;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            DynamicComponent dynamicComponentValueOf = null;
            if (name != null) {
                try {
                    String upperCase = name.toUpperCase();
                    Intrinsics.checkNotNullExpressionValue(upperCase, "");
                    dynamicComponentValueOf = DynamicComponent.valueOf(upperCase);
                    int i4 = FlutterError + 25;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                } catch (Exception unused) {
                }
            }
            return dynamicComponentValueOf;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static DynamicComponent valueOf(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DynamicComponent dynamicComponent = (DynamicComponent) Enum.valueOf(DynamicComponent.class, str);
        int i3 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 66 / 0;
        }
        return dynamicComponent;
    }

    public static DynamicComponent[] values() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (DynamicComponent[]) $VALUES.clone();
        }
        int i3 = 33 / 0;
        return (DynamicComponent[]) $VALUES.clone();
    }

    public final int getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.type;
        int i6 = i2 + 99;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getTextStyle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.textStyle;
        int i6 = i3 + 57;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final KClass<?> getObjectType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        KClass<?> kClass = this.objectType;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return kClass;
        }
        throw null;
    }

    public final String getComponentName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.componentName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = this.color;
        int i4 = i3 + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return num;
        }
        obj.hashCode();
        throw null;
    }

    public static EnumEntries<DynamicComponent> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        EnumEntries<DynamicComponent> enumEntries = $ENTRIES;
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return enumEntries;
        }
        throw null;
    }

    private static final /* synthetic */ DynamicComponent[] $values() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        DynamicComponent[] dynamicComponentArr = {H1DARK, H2DARK, H3DARK, H4DARK, H5DARK, H6DARK, H1GREYDARK, H2GREYDARK, H3GREYDARK, H4GREYDARK, H5GREYDARK, H6GREYDARK, H1LIGTH, H2LIGTH, H3LIGTH, H4LIGTH, H5LIGTH, H6LIGTH, H1GREYLIGTH, H2GREYLIGTH, H3GREYLIGHT, H4GREYLIGTH, H5GREYLIGTH, H6GREYLIGTH, DOWNLOADBUTTONDARK, DOWNLOADBUTTONLIGTH, ITEMDARK, ITEMLIGTH, ITEMDOWNLOADDARK, ITEMDOWNLOADLIGTH, HOMELINECHART, HOMELINECHARTEMPTY, HOMELINECHARTERROR, HOMEITEM, HOMEPOSITION, HOMEUPDATEDAT, OPTIONPREVIEW, PORTFOLIOCIRCLECHARTBIG, PORTFOLIOCIRCLECHART, ACCOUNTITEM, VALUEACCOUNTITEM, VALUELINKEDACCOUNTITEM, SIMPLEITEM, UNDERLINEBUTTON, EXPANDABLEITEM, EXPANDABLECHILD, H3DARKBOLD, H4DARKBULLET, PRODUCTDETAILPREVIEW, PRODUCTDETAILITEM, HOMETED, WITHDRAWALITEM, SIMPLEPIECHART, SIMPLEPIECHARTERROR, TAGITEM, WEALTHLINECHART, WEALTHBARCHART, OPTIONFILTER, STACKDOUBLEITEM, DOUBLERIGHTITEM, SELECTABLETEXTVIEW, PRODUCTCIRCLECHART, PRODUCTHEADERDESCRIPTION, DISCLAIMER, ASSETCARDFUNDS, ASSETCARDFIXEDINCOME, ASSETCARDTREASURY, ASSETCARDPRIVATEPENSION, ASSETCARDCOE, NEWS, CHECKMARKITEM, SINGLECHECK, MULTICHECK, CURRENCYTEXTINPUT, FEEDITEM, FEEDHEADER, VIDEOCONTENT, FEEDWARNING, EXCHANGEITEM, OPTIONPREVIEWWITHBUTTON, WATCHLISTEMPTYSTATE, SIMPLELINEARHORIZONTAL, INSIGHTHEADER, INSIGHTITEM, INSIGHTICONITEM, STACKITEM, PORTFOLIOCIRCLECHARTWITHORDER, HEADERITEM, HEADERSTATISTICS, STATISTICS, WEALTHPRODUCTHEADER, ASSETCARD, PRODUCTSECTION, SIMPLEVERTICALITEM, SIMPLEHEADERITEM, CENTERVALUEHEADERITEM, WEALTHBARCHARTV2, OFFSHOREITEM, SIMPLEVERTICALOPTIONITEM, LINKBUTTON, PRODUCTDETAILSECTIONHEADER, PRODUCTDETAILHEADER, PRODUCTDETAILDISCLAIMER, PRODUCTDETAILORDERS, PRODUCTDETAILTEXT, PRODUCTDOWNLOADS, PRODUCTDETAILMULTIPLEDISCLAIMER, PLACEHOLDER, BOOKTRADINGITEM, INFOBUTTON, RISKGENIUS, SIMPLEHEADER, EMPTYSTATEACTION, EMPTYSTATEICON, TITLESEPARATOR, CALLTOACTION};
        int i5 = i3 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return dynamicComponentArr;
    }
}
