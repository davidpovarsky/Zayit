package oldzman

import com.kosherjava.zmanim.ComplexZmanimCalendar
import com.kosherjava.zmanim.util.GeoLocation
import io.github.kdroidfilter.seforimapp.earthwidget.*
import java.io.File
import java.time.*
import java.util.*
import kotlin.test.Test
import kotlin.time.Duration.Companion.minutes

class OldVsNewTest {
    private class C(val n: String, val lat: Double, val lon: Double, val el: Double, val tz: String, val il: Boolean)
    @Test fun compare() {
        val out = StringBuilder()
        val cities = listOf(C("Jerusalem",31.7683,35.2137,800.0,"Asia/Jerusalem",true), C("BneiBrak",32.0807,34.8338,35.0,"Asia/Jerusalem",true), C("NewYork",40.7128,-74.006,10.0,"America/New_York",false), C("London",51.5074,-0.1278,11.0,"Europe/London",false))
        val dates = listOf(LocalDate.of(2026,3,20), LocalDate.of(2026,6,19), LocalDate.of(2026,9,25), LocalDate.of(2026,12,25)) // Fridays
        for (c in cities) for (d in dates) for (o in ZmanimOpinion.entries) {
            val tz = TimeZone.getTimeZone(c.tz)
            fun cal(x: LocalDate) = Calendar.getInstance(tz).apply { clear(); set(x.year, x.monthValue-1, x.dayOfMonth, 12, 0, 0) }
            val geo = GeoLocation("x", c.lat, c.lon, c.el, tz)
            fun cx(x: LocalDate = d) = ComplexZmanimCalendar(geo).apply { calendar = cal(x) }
            fun ro(x: LocalDate = d) = ROZmanimCalendar(geo).apply { calendar = cal(x); isUseElevation = false; isUseAmudehHoraah = !c.il }
            val s = d.plusDays(1); val k = cx(); val r = ro(); val ks = cx(s); val rs = ro(s)
            fun plus(x: Date?, m: Int) = x?.let { Date(it.time + m*60000L) }
            val jlm = c.n == "Jerusalem"
            val old: List<Date?> = if (o == ZmanimOpinion.DEFAULT) listOf(k.alosHashachar,k.sunrise,k.sofZmanShmaGRA,k.sofZmanShmaMGA,k.sofZmanTfilaGRA,k.sofZmanTfilaMGA,k.chatzos,k.minchaGedola,k.minchaKetana,k.plagHamincha,k.sunset,k.tzais,k.tzais72,k.solarMidnight,
                plus(k.seaLevelSunset, if (jlm) -40 else -18), if (jlm) plus(ks.sunset,40) else ks.tzais)
            else listOf(r.getAlotHashachar72Zmaniyot(),r.sunrise,k.sofZmanShmaGRA,r.getSofZmanShmaMGA72MinutesZmanis(),k.sofZmanTfilaGRA,r.getSofZmanTfilaMGA72MinutesZmanis(),r.getChatzotHayom(),r.getMinchaGedolaGreaterThan30(),r.minchaKetana,r.getPlagHaminchaYalkutYosef(),r.sunset,r.getTzeit(),if (c.il) r.getTzais72Zmanis() else r.getTzais72ZmanisLkulah(),r.getChatzotLayla(),
                r.getCandleLightingWithElevation(20.0), if (c.il) rs.getTzaisAteretTorah(30.0) else rs.getTzeitShabbatAmudeiHoraah())
            val loc = EarthWidgetLocation(c.lat, c.lon, c.el, tz)
            val t = computeZmanimTimes(d, loc, o, c.il)
            val e = zmanimCalendar(d, loc, o, c.il); val x = zmanimCalendar(s, loc, o, c.il)
            val candle: Date?; val exit: Date?
            if (o == ZmanimOpinion.DEFAULT) { candle = e.seaLevelSunset?.minus((if (jlm) 40 else 18).minutes)?.toDate(); exit = if (jlm) x.seaLevelSunset?.plus(40.minutes)?.toDate() else x.tzais.toDate() }
            else { candle = e.ohrHaChaimSunset?.minus(20.minutes)?.toDate(); x.ateretTorahSunsetOffset = if (c.il) 30.0 else 40.0; exit = x.tzaisAteretTorah.toDate() }
            val new = listOf(t.alosHashachar,t.sunrise,t.sofZmanShmaGra,t.sofZmanShmaMga,t.sofZmanTfilaGra,t.sofZmanTfilaMga,t.chatzosHayom,t.minchaGedola,t.minchaKetana,t.plagHamincha,t.sunset,t.tzais,t.tzaisRabbeinuTam,t.chatzosLayla,candle,exit)
            val names = listOf("alos","sunrise","shmaGra","shmaMga","tfilaGra","tfilaMga","chatzos","minchaG","minchaK","plag","sunset","tzais","tzaisRT","midnight","candles","shabbatEnd")
            fun f(v: Date?) = v?.toInstant()?.atZone(tz.toZoneId())?.toLocalTime()?.withNano(0)?.toString() ?: "-"
            names.indices.forEach { i -> val a = old[i]; val b = new[i]; out.append("ZCMP ${c.n} $d $o ${names[i]} ${f(a)} ${f(b)} ${if (a != null && b != null) (b.time - a.time)/1000 else "NA"}\n") }
        }
        println(out); File("build/reports/tests").mkdirs(); File("build/reports/tests/zmanim-compare.txt").writeText(out.toString())
    }
}
