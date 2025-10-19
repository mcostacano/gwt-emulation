package java.util;

import com.google.gwt.core.client.GWT;
import com.google.gwt.i18n.client.TimeZone;
import com.google.gwt.i18n.client.TimeZoneInfo;
import com.google.gwt.i18n.client.constants.TimeZoneConstants;

class GwtZoneInfoProvider {

  private TimeZoneConstants timeZoneConstants;
  private Map<String, TimeZoneContainer> map = new HashMap<String, TimeZoneContainer>();

  private static GwtZoneInfoProvider singleton;

  public static GwtZoneInfoProvider singleton() {
    if (singleton == null) {
      singleton = new GwtZoneInfoProvider();
    }
    return singleton;
  }

  GwtZoneInfoProvider() {
    timeZoneConstants = (TimeZoneConstants) GWT.create(TimeZoneConstants.class);

    // http://google-web-toolkit.googlecode.com/svn/trunk/user/src/com/google/gwt/i18n/client/constants/TimeZoneConstants.properties
    // awk '{print "add(timeZoneConstants."$1"());" }' tz_constants.txt

    for (int i = -14; i < 13; i++) {
      String sign = i < 0 ? "" : "+";
      String name = "Etc/GMT" + sign + i;
      map.put(name, new TimeZoneContainer(name, null, TimeZone.createTimeZone(i * 60), null));
    }

    add(timeZoneConstants.africaAbidjan());

    add(timeZoneConstants.africaAccra());

    add(timeZoneConstants.africaAddisAbaba());

    add(timeZoneConstants.africaAlgiers());

    add(timeZoneConstants.africaAsmera());

    add(timeZoneConstants.africaBamako());

    add(timeZoneConstants.africaBangui());

    add(timeZoneConstants.africaBanjul());

    add(timeZoneConstants.africaBissau());

    add(timeZoneConstants.africaBlantyre());

    add(timeZoneConstants.africaBrazzaville());

    add(timeZoneConstants.africaBujumbura());

    add(timeZoneConstants.africaCairo());

    add(timeZoneConstants.africaCasablanca());

    add(timeZoneConstants.africaCeuta());

    add(timeZoneConstants.africaConakry());

    add(timeZoneConstants.africaDakar());

    add(timeZoneConstants.africaDaresSalaam());

    add(timeZoneConstants.africaDjibouti());

    add(timeZoneConstants.africaDouala());

    add(timeZoneConstants.africaElAaiun());

    add(timeZoneConstants.africaFreetown());

    add(timeZoneConstants.africaGaborone());

    add(timeZoneConstants.africaHarare());

    add(timeZoneConstants.africaJohannesburg());

    add(timeZoneConstants.africaKampala());

    add(timeZoneConstants.africaKhartoum());

    add(timeZoneConstants.africaKigali());

    add(timeZoneConstants.africaKinshasa());

    add(timeZoneConstants.africaLagos());

    add(timeZoneConstants.africaLibreville());

    add(timeZoneConstants.africaLome());

    add(timeZoneConstants.africaLuanda());

    add(timeZoneConstants.africaLubumbashi());

    add(timeZoneConstants.africaLusaka());

    add(timeZoneConstants.africaMalabo());

    add(timeZoneConstants.africaMaputo());

    add(timeZoneConstants.africaMaseru());

    add(timeZoneConstants.africaMbabane());

    add(timeZoneConstants.africaMogadishu());

    add(timeZoneConstants.africaMonrovia());

    add(timeZoneConstants.africaNairobi());

    add(timeZoneConstants.africaNdjamena());

    add(timeZoneConstants.africaNiamey());

    add(timeZoneConstants.africaNouakchott());

    add(timeZoneConstants.africaOuagadougou());

    add(timeZoneConstants.africaPortoNovo());

    add(timeZoneConstants.africaSaoTome());

    add(timeZoneConstants.africaTripoli());

    add(timeZoneConstants.africaTunis());

    add(timeZoneConstants.africaWindhoek());

    add(timeZoneConstants.americaAdak());

    add(timeZoneConstants.americaAnchorage());

    add(timeZoneConstants.americaAnguilla());

    add(timeZoneConstants.americaAntigua());

    add(timeZoneConstants.americaAraguaina());

    add(timeZoneConstants.americaArgentinaLaRioja());

    add(timeZoneConstants.americaArgentinaRioGallegos());

    add(timeZoneConstants.americaArgentinaSalta());

    add(timeZoneConstants.americaArgentinaSanJuan());

    add(timeZoneConstants.americaArgentinaSanLuis());

    add(timeZoneConstants.americaArgentinaTucuman());

    add(timeZoneConstants.americaArgentinaUshuaia());

    add(timeZoneConstants.americaAruba());

    add(timeZoneConstants.americaAsuncion());

    add(timeZoneConstants.americaBahia());

    add(timeZoneConstants.americaBahiaBanderas());

    add(timeZoneConstants.americaBarbados());

    add(timeZoneConstants.americaBelem());

    add(timeZoneConstants.americaBelize());

    add(timeZoneConstants.americaBlancSablon());

    add(timeZoneConstants.americaBoaVista());

    add(timeZoneConstants.americaBogota());

    add(timeZoneConstants.americaBoise());

    add(timeZoneConstants.americaBuenosAires());

    add(timeZoneConstants.americaCambridgeBay());

    add(timeZoneConstants.americaCampoGrande());

    add(timeZoneConstants.americaCancun());

    add(timeZoneConstants.americaCaracas());

    add(timeZoneConstants.americaCatamarca());

    add(timeZoneConstants.americaCayenne());

    add(timeZoneConstants.americaCayman());

    add(timeZoneConstants.americaChicago());

    add(timeZoneConstants.americaChihuahua());

    add(timeZoneConstants.americaCoralHarbour());

    add(timeZoneConstants.americaCordoba());

    add(timeZoneConstants.americaCostaRica());

    add(timeZoneConstants.americaCreston());

    add(timeZoneConstants.americaCuiaba());

    add(timeZoneConstants.americaCuracao());

    add(timeZoneConstants.americaDanmarkshavn());

    add(timeZoneConstants.americaDawson());

    add(timeZoneConstants.americaDawsonCreek());

    add(timeZoneConstants.americaDenver());

    add(timeZoneConstants.americaDetroit());

    add(timeZoneConstants.americaDominica());

    add(timeZoneConstants.americaEdmonton());

    add(timeZoneConstants.americaEirunepe());

    add(timeZoneConstants.americaElSalvador());

    add(timeZoneConstants.americaFortaleza());

    add(timeZoneConstants.americaGlaceBay());

    add(timeZoneConstants.americaGodthab());

    add(timeZoneConstants.americaGooseBay());

    add(timeZoneConstants.americaGrandTurk());

    add(timeZoneConstants.americaGrenada());

    add(timeZoneConstants.americaGuadeloupe());

    add(timeZoneConstants.americaGuatemala());

    add(timeZoneConstants.americaGuayaquil());

    add(timeZoneConstants.americaGuyana());

    add(timeZoneConstants.americaHalifax());

    add(timeZoneConstants.americaHavana());

    add(timeZoneConstants.americaHermosillo());

    add(timeZoneConstants.americaIndianaKnox());

    add(timeZoneConstants.americaIndianaMarengo());

    add(timeZoneConstants.americaIndianaPetersburg());

    add(timeZoneConstants.americaIndianapolis());

    add(timeZoneConstants.americaIndianaTellCity());

    add(timeZoneConstants.americaIndianaVevay());

    add(timeZoneConstants.americaIndianaVincennes());

    add(timeZoneConstants.americaIndianaWinamac());

    add(timeZoneConstants.americaInuvik());

    add(timeZoneConstants.americaIqaluit());

    add(timeZoneConstants.americaJamaica());

    add(timeZoneConstants.americaJujuy());

    add(timeZoneConstants.americaJuneau());

    add(timeZoneConstants.americaKentuckyMonticello());

    add(timeZoneConstants.americaKralendijk());

    add(timeZoneConstants.americaLaPaz());

    add(timeZoneConstants.americaLima());

    add(timeZoneConstants.americaLosAngeles());

    add(timeZoneConstants.americaLouisville());

    add(timeZoneConstants.americaLowerPrinces());

    add(timeZoneConstants.americaMaceio());

    add(timeZoneConstants.americaManagua());

    add(timeZoneConstants.americaManaus());

    add(timeZoneConstants.americaMarigot());

    add(timeZoneConstants.americaMartinique());

    add(timeZoneConstants.americaMatamoros());

    add(timeZoneConstants.americaMazatlan());

    add(timeZoneConstants.americaMendoza());

    add(timeZoneConstants.americaMenominee());

    add(timeZoneConstants.americaMerida());

    add(timeZoneConstants.americaMetlakatla());

    add(timeZoneConstants.americaMexicoCity());

    add(timeZoneConstants.americaMiquelon());

    add(timeZoneConstants.americaMoncton());

    add(timeZoneConstants.americaMonterrey());

    add(timeZoneConstants.americaMontevideo());

    add(timeZoneConstants.americaMontserrat());

    add(timeZoneConstants.americaNassau());

    add(timeZoneConstants.americaNewYork());

    add(timeZoneConstants.americaNipigon());

    add(timeZoneConstants.americaNome());

    add(timeZoneConstants.americaNoronha());

    add(timeZoneConstants.americaNorthDakotaBeulah());

    add(timeZoneConstants.americaNorthDakotaCenter());

    add(timeZoneConstants.americaNorthDakotaNewSalem());

    add(timeZoneConstants.americaOjinaga());

    add(timeZoneConstants.americaPanama());

    add(timeZoneConstants.americaPangnirtung());

    add(timeZoneConstants.americaParamaribo());

    add(timeZoneConstants.americaPhoenix());

    add(timeZoneConstants.americaPortauPrince());

    add(timeZoneConstants.americaPortofSpain());

    add(timeZoneConstants.americaPortoVelho());

    add(timeZoneConstants.americaPuertoRico());

    add(timeZoneConstants.americaRainyRiver());

    add(timeZoneConstants.americaRankinInlet());

    add(timeZoneConstants.americaRecife());

    add(timeZoneConstants.americaRegina());

    add(timeZoneConstants.americaResolute());

    add(timeZoneConstants.americaRioBranco());

    add(timeZoneConstants.americaSantaIsabel());

    add(timeZoneConstants.americaSantarem());

    add(timeZoneConstants.americaSantiago());

    add(timeZoneConstants.americaSantoDomingo());

    add(timeZoneConstants.americaSaoPaulo());

    add(timeZoneConstants.americaScoresbysund());

    add(timeZoneConstants.americaSitka());

    add(timeZoneConstants.americaStBarthelemy());

    add(timeZoneConstants.americaStJohns());

    add(timeZoneConstants.americaStKitts());

    add(timeZoneConstants.americaStLucia());

    add(timeZoneConstants.americaStThomas());

    add(timeZoneConstants.americaStVincent());

    add(timeZoneConstants.americaSwiftCurrent());

    add(timeZoneConstants.americaTegucigalpa());

    add(timeZoneConstants.americaThule());

    add(timeZoneConstants.americaThunderBay());

    add(timeZoneConstants.americaTijuana());

    add(timeZoneConstants.americaToronto());

    add(timeZoneConstants.americaTortola());

    add(timeZoneConstants.americaVancouver());

    add(timeZoneConstants.americaWhitehorse());

    add(timeZoneConstants.americaWinnipeg());

    add(timeZoneConstants.americaYakutat());

    add(timeZoneConstants.americaYellowknife());

    add(timeZoneConstants.antarcticaCasey());

    add(timeZoneConstants.antarcticaDavis());

    add(timeZoneConstants.antarcticaDumontDUrville());

    add(timeZoneConstants.antarcticaMacquarie());

    add(timeZoneConstants.antarcticaMawson());

    add(timeZoneConstants.antarcticaMcMurdo());

    add(timeZoneConstants.antarcticaPalmer());

    add(timeZoneConstants.antarcticaRothera());

    add(timeZoneConstants.antarcticaSyowa());

    add(timeZoneConstants.antarcticaVostok());

    add(timeZoneConstants.arcticLongyearbyen());

    add(timeZoneConstants.asiaAden());

    add(timeZoneConstants.asiaAlmaty());

    add(timeZoneConstants.asiaAmman());

    add(timeZoneConstants.asiaAnadyr());

    add(timeZoneConstants.asiaAqtau());

    add(timeZoneConstants.asiaAqtobe());

    add(timeZoneConstants.asiaAshgabat());

    add(timeZoneConstants.asiaBaghdad());

    add(timeZoneConstants.asiaBahrain());

    add(timeZoneConstants.asiaBaku());

    add(timeZoneConstants.asiaBangkok());

    add(timeZoneConstants.asiaBeirut());

    add(timeZoneConstants.asiaBishkek());

    add(timeZoneConstants.asiaBrunei());

    add(timeZoneConstants.asiaCalcutta());

    add(timeZoneConstants.asiaChoibalsan());

    add(timeZoneConstants.asiaChongqing());

    add(timeZoneConstants.asiaColombo());

    add(timeZoneConstants.asiaDamascus());

    add(timeZoneConstants.asiaDhaka());

    add(timeZoneConstants.asiaDili());

    add(timeZoneConstants.asiaDubai());

    add(timeZoneConstants.asiaDushanbe());

    add(timeZoneConstants.asiaGaza());

    add(timeZoneConstants.asiaHarbin());

    add(timeZoneConstants.asiaHongKong());

    add(timeZoneConstants.asiaHovd());

    add(timeZoneConstants.asiaIrkutsk());

    add(timeZoneConstants.asiaJakarta());

    add(timeZoneConstants.asiaJayapura());

    add(timeZoneConstants.asiaJerusalem());

    add(timeZoneConstants.asiaKabul());

    add(timeZoneConstants.asiaKamchatka());

    add(timeZoneConstants.asiaKarachi());

    add(timeZoneConstants.asiaKashgar());

    add(timeZoneConstants.asiaKatmandu());

    add(timeZoneConstants.asiaKrasnoyarsk());

    add(timeZoneConstants.asiaKualaLumpur());

    add(timeZoneConstants.asiaKuching());

    add(timeZoneConstants.asiaKuwait());

    add(timeZoneConstants.asiaMacau());

    add(timeZoneConstants.asiaMagadan());

    add(timeZoneConstants.asiaMakassar());

    add(timeZoneConstants.asiaManila());

    add(timeZoneConstants.asiaMuscat());

    add(timeZoneConstants.asiaNicosia());

    add(timeZoneConstants.asiaNovokuznetsk());

    add(timeZoneConstants.asiaNovosibirsk());

    add(timeZoneConstants.asiaOmsk());

    add(timeZoneConstants.asiaOral());

    add(timeZoneConstants.asiaPhnomPenh());

    add(timeZoneConstants.asiaPontianak());

    add(timeZoneConstants.asiaPyongyang());

    add(timeZoneConstants.asiaQatar());

    add(timeZoneConstants.asiaQyzylorda());

    add(timeZoneConstants.asiaRangoon());

    add(timeZoneConstants.asiaRiyadh());

    add(timeZoneConstants.asiaSaigon());

    add(timeZoneConstants.asiaSakhalin());

    add(timeZoneConstants.asiaSamarkand());

    add(timeZoneConstants.asiaSeoul());

    add(timeZoneConstants.asiaShanghai());

    add(timeZoneConstants.asiaSingapore());

    add(timeZoneConstants.asiaTaipei());

    add(timeZoneConstants.asiaTashkent());

    add(timeZoneConstants.asiaTbilisi());

    add(timeZoneConstants.asiaTehran());

    add(timeZoneConstants.asiaThimphu());

    add(timeZoneConstants.asiaTokyo());

    add(timeZoneConstants.asiaUlaanbaatar());

    add(timeZoneConstants.asiaUrumqi());

    add(timeZoneConstants.asiaVientiane());

    add(timeZoneConstants.asiaVladivostok());

    add(timeZoneConstants.asiaYakutsk());

    add(timeZoneConstants.asiaYekaterinburg());

    add(timeZoneConstants.asiaYerevan());

    add(timeZoneConstants.atlanticAzores());

    add(timeZoneConstants.atlanticBermuda());

    add(timeZoneConstants.atlanticCanary());

    add(timeZoneConstants.atlanticCapeVerde());

    add(timeZoneConstants.atlanticFaeroe());

    add(timeZoneConstants.atlanticMadeira());

    add(timeZoneConstants.atlanticReykjavik());

    add(timeZoneConstants.atlanticSouthGeorgia());

    add(timeZoneConstants.atlanticStanley());

    add(timeZoneConstants.atlanticStHelena());

    add(timeZoneConstants.australiaAdelaide());

    add(timeZoneConstants.australiaBrisbane());

    add(timeZoneConstants.australiaBrokenHill());

    add(timeZoneConstants.australiaCurrie());

    add(timeZoneConstants.australiaDarwin());

    add(timeZoneConstants.australiaEucla());

    add(timeZoneConstants.australiaHobart());

    add(timeZoneConstants.australiaLindeman());

    add(timeZoneConstants.australiaLordHowe());

    add(timeZoneConstants.australiaMelbourne());

    add(timeZoneConstants.australiaPerth());

    add(timeZoneConstants.australiaSydney());

    add(timeZoneConstants.cST6CDT());

    add(timeZoneConstants.eST5EDT());

    add(timeZoneConstants.europeAmsterdam());

    add(timeZoneConstants.europeAndorra());

    add(timeZoneConstants.europeAthens());

    add(timeZoneConstants.europeBelgrade());

    add(timeZoneConstants.europeBerlin());

    add(timeZoneConstants.europeBratislava());

    add(timeZoneConstants.europeBrussels());

    add(timeZoneConstants.europeBucharest());

    add(timeZoneConstants.europeBudapest());

    add(timeZoneConstants.europeChisinau());

    add(timeZoneConstants.europeCopenhagen());

    add(timeZoneConstants.europeDublin());

    add(timeZoneConstants.europeGibraltar());

    add(timeZoneConstants.europeGuernsey());

    add(timeZoneConstants.europeHelsinki());

    add(timeZoneConstants.europeIsleofMan());

    add(timeZoneConstants.europeIstanbul());

    add(timeZoneConstants.europeJersey());

    add(timeZoneConstants.europeKaliningrad());

    add(timeZoneConstants.europeKiev());

    add(timeZoneConstants.europeLisbon());

    add(timeZoneConstants.europeLjubljana());

    add(timeZoneConstants.europeLondon());

    add(timeZoneConstants.europeLuxembourg());

    add(timeZoneConstants.europeMadrid());

    add(timeZoneConstants.europeMalta());

    add(timeZoneConstants.europeMariehamn());

    add(timeZoneConstants.europeMinsk());

    add(timeZoneConstants.europeMonaco());

    add(timeZoneConstants.europeMoscow());

    add(timeZoneConstants.europeOslo());

    add(timeZoneConstants.europeParis());

    add(timeZoneConstants.europePodgorica());

    add(timeZoneConstants.europePrague());

    add(timeZoneConstants.europeRiga());

    add(timeZoneConstants.europeRome());

    add(timeZoneConstants.europeSamara());

    add(timeZoneConstants.europeSanMarino());

    add(timeZoneConstants.europeSarajevo());

    add(timeZoneConstants.europeSimferopol());

    add(timeZoneConstants.europeSkopje());

    add(timeZoneConstants.europeSofia());

    add(timeZoneConstants.europeStockholm());

    add(timeZoneConstants.europeTallinn());

    add(timeZoneConstants.europeTirane());

    add(timeZoneConstants.europeUzhgorod());

    add(timeZoneConstants.europeVaduz());

    add(timeZoneConstants.europeVatican());

    add(timeZoneConstants.europeVienna());

    add(timeZoneConstants.europeVilnius());

    add(timeZoneConstants.europeVolgograd());

    add(timeZoneConstants.europeWarsaw());

    add(timeZoneConstants.europeZagreb());

    add(timeZoneConstants.europeZaporozhye());

    add(timeZoneConstants.europeZurich());

    add(timeZoneConstants.indianAntananarivo());

    add(timeZoneConstants.indianChagos());

    add(timeZoneConstants.indianChristmas());

    add(timeZoneConstants.indianCocos());

    add(timeZoneConstants.indianComoro());

    add(timeZoneConstants.indianKerguelen());

    add(timeZoneConstants.indianMahe());

    add(timeZoneConstants.indianMaldives());

    add(timeZoneConstants.indianMauritius());

    add(timeZoneConstants.indianMayotte());

    add(timeZoneConstants.indianReunion());

    add(timeZoneConstants.mST7MDT());

    add(timeZoneConstants.pacificApia());

    add(timeZoneConstants.pacificAuckland());

    add(timeZoneConstants.pacificChatham());

    add(timeZoneConstants.pacificEaster());

    add(timeZoneConstants.pacificEfate());

    add(timeZoneConstants.pacificEnderbury());

    add(timeZoneConstants.pacificFakaofo());

    add(timeZoneConstants.pacificFiji());

    add(timeZoneConstants.pacificFunafuti());

    add(timeZoneConstants.pacificGalapagos());

    add(timeZoneConstants.pacificGambier());

    add(timeZoneConstants.pacificGuadalcanal());

    add(timeZoneConstants.pacificGuam());

    add(timeZoneConstants.pacificHonolulu());

    add(timeZoneConstants.pacificJohnston());

    add(timeZoneConstants.pacificKiritimati());

    add(timeZoneConstants.pacificKosrae());

    add(timeZoneConstants.pacificKwajalein());

    add(timeZoneConstants.pacificMajuro());

    add(timeZoneConstants.pacificMarquesas());

    add(timeZoneConstants.pacificMidway());

    add(timeZoneConstants.pacificNauru());

    add(timeZoneConstants.pacificNiue());

    add(timeZoneConstants.pacificNorfolk());

    add(timeZoneConstants.pacificNoumea());

    add(timeZoneConstants.pacificPagoPago());

    add(timeZoneConstants.pacificPalau());

    add(timeZoneConstants.pacificPitcairn());

    add(timeZoneConstants.pacificPonape());

    add(timeZoneConstants.pacificPortMoresby());

    add(timeZoneConstants.pacificRarotonga());

    add(timeZoneConstants.pacificSaipan());

    add(timeZoneConstants.pacificTahiti());

    add(timeZoneConstants.pacificTarawa());

    add(timeZoneConstants.pacificTongatapu());

    add(timeZoneConstants.pacificTruk());

    add(timeZoneConstants.pacificWake());

    add(timeZoneConstants.pacificWallis());

    add(timeZoneConstants.pST8PDT());
  }

  private void add(String string) {

    TimeZoneInfo tzi = TimeZoneInfo.buildTimeZoneData(string);
    TimeZone timeZone = TimeZone.createTimeZone(tzi);
    map.put(timeZone.getID(), new TimeZoneContainer(null, tzi, timeZone, string));
  }

  public Set<String> getAvailableIDs() {
    return map.keySet();
  }

  public TimeZone getZone(String id) {

    return map.get(id).getTimeZone();
  }

  public TimeZoneContainer getTimeZoneContainer(String id) {
    return map.get(id);
  }

  public TimeZoneConstants getTimeZoneConstants() {
    return timeZoneConstants;
  }
}
