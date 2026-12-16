<!DOCTYPE html>
<html lang="bn">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<meta name="app-build" content="auto">
<title>আজকের কাজ — আপডেটেড ডিজাইন</title>
<style>
:root{
  --bg:#eef2f7;--c:#ffffff;--c2:#f8fafc;--t:#0f172a;--m:#526071;
  --p:#16a34a;--p2:#15803d;--pg:rgba(22,163,74,.14);
  --g:#16a34a;--r:#ef4444;--y:#f59e0b;--bl:#2563eb;--pu:#7c3aed;
  --b:#dbe3ee;--sh:0 10px 26px rgba(15,23,42,.08);
  --ghost-bg:rgba(22,163,74,.10);--ghost-t:#15803d;--ghost-b:#16a34a
}
body.d{
  --bg:#060a12;--c:#111927;--c2:#172234;--t:#f8fafc;--m:#94a3b8;
  --p:#22c55e;--p2:#16a34a;--pg:rgba(34,197,94,.18);
  --g:#22c55e;--r:#f87171;--y:#fbbf24;--bl:#60a5fa;--pu:#a78bfa;
  --b:#233044;--sh:0 14px 32px rgba(0,0,0,.55);
  --ghost-bg:rgba(34,197,94,.18);--ghost-t:#86efac;--ghost-b:#22c55e
}
body.amoled{
  --bg:#000000;--c:#09090b;--c2:#121215;--t:#ffffff;--m:#a1a1aa;
  --p:#22c55e;--p2:#16a34a;--pg:rgba(34,197,94,.22);
  --g:#22c55e;--r:#f87171;--y:#fbbf24;--bl:#60a5fa;--pu:#a78bfa;
  --b:#27272a;--sh:0 0 0 1px #1f1f23;
  --ghost-bg:rgba(34,197,94,.24);--ghost-t:#bbf7d0;--ghost-b:#4ade80
}
*{box-sizing:border-box;-webkit-tap-highlight-color:transparent}
body{margin:0;font-family:system-ui,-apple-system,"Noto Sans Bengali",sans-serif;background:var(--bg);color:var(--t);padding-bottom:96px;line-height:1.5}

header{background:linear-gradient(125deg,#052e16 0%,#065f46 55%,#16a34a 100%);color:#fff;padding:15px 16px;font-size:18px;font-weight:800;position:sticky;top:0;z-index:5;display:flex;justify-content:space-between;align-items:center;gap:8px;box-shadow:0 10px 26px rgba(0,0,0,.3);border-bottom:1px solid rgba(134,239,172,.35)}
body.amoled header{background:linear-gradient(125deg,#000000 0%,#052e16 65%,#065f46 100%);border-bottom:1px solid #22c55e}
.hdr-t{display:flex;align-items:center;gap:8px;min-width:0;flex-wrap:wrap}
.hdr-badge{background:rgba(255,255,255,.16);border:1px solid rgba(255,255,255,.28);padding:2px 8px;border-radius:99px;font-size:12px;font-weight:800}
.hdr-right{display:flex;align-items:center;gap:8px;flex-shrink:0}
.sync-pill{display:inline-flex;align-items:center;gap:6px;font-size:11px;font-weight:800;padding:4px 9px;border-radius:99px;border:1px solid rgba(255,255,255,.28);background:rgba(15,23,42,.35);color:#fde68a;white-space:nowrap}
.sync-pill.st-offline{color:#fecaca;border-color:rgba(248,113,113,.55);background:rgba(127,29,29,.45)}
.sync-pill.st-syncing{color:#fef08a;border-color:rgba(251,191,36,.6);background:rgba(120,53,15,.45)}
.sync-pill.st-complete{color:#bbf7d0;border-color:rgba(74,222,128,.65);background:rgba(20,83,45,.55)}
.sync-dot{width:8px;height:8px;border-radius:50%;background:currentColor;flex-shrink:0}
.bell{position:relative;background:rgba(255,255,255,.15);border:1px solid rgba(255,255,255,.28);color:#fff;font-size:19px;width:42px;height:42px;border-radius:14px;cursor:pointer}
.cnt{position:absolute;top:-5px;right:-5px;background:var(--r);color:#fff;font-size:11px;font-weight:700;min-width:20px;height:20px;border-radius:99px;display:flex;align-items:center;justify-content:center;padding:0 5px}

nav{position:fixed;bottom:10px;left:12px;right:12px;max-width:660px;margin:0 auto;display:flex;background:var(--c);border:1px solid var(--b);border-radius:20px;z-index:5;box-shadow:0 12px 30px rgba(0,0,0,.28);overflow:hidden}
nav button{flex:1;padding:11px 2px;border:0;background:none;color:var(--m);font-size:12px;cursor:pointer;transition:.16s}
nav button.active{color:var(--p);font-weight:800;background:var(--pg);box-shadow:inset 0 -3px 0 var(--p)}

main{padding:14px;max-width:680px;margin:0 auto}

.hello{background:linear-gradient(135deg,rgba(22,163,74,.14),var(--c) 45%,var(--c2) 100%);border:1px solid var(--b);border-left:5px solid var(--p);border-radius:22px;padding:16px 18px;margin-bottom:14px;box-shadow:var(--sh);display:flex;justify-content:space-between;align-items:center;gap:10px}
.hello h2{margin:0;font-size:20px;font-weight:800}
.hello p{margin:4px 0 0;color:var(--m);font-size:13px}
.hello-pill{background:var(--pg);color:var(--p);border:1px solid rgba(34,197,94,.35);padding:6px 11px;border-radius:12px;font-size:12px;font-weight:800;white-space:nowrap}

.quick{display:grid;grid-template-columns:repeat(4,1fr);gap:9px;margin-bottom:14px}
.quick button{background:var(--c);border:1px solid var(--b);border-left:5px solid var(--p);border-radius:18px;padding:13px 4px;font-size:12px;font-weight:700;color:var(--t);box-shadow:var(--sh);cursor:pointer}
.quick button:nth-child(2){border-left-color:var(--bl)}
.quick button:nth-child(3){border-left-color:var(--y)}
.quick button:nth-child(4){border-left-color:var(--pu)}
.quick button:active{background:var(--pg);transform:scale(.96)}
.qi{font-size:21px;display:block;margin-bottom:4px}

.stats{display:grid;grid-template-columns:1fr 1fr;gap:10px;margin-bottom:14px}
.stat{background:var(--c);border:1px solid var(--b);border-left:5px solid var(--p);border-radius:20px;padding:15px 16px;text-align:left;color:var(--t);cursor:pointer;box-shadow:var(--sh);position:relative;overflow:hidden}
.stat:nth-child(2){border-left-color:var(--g)}
.stat:nth-child(3){border-left-color:var(--r)}
.stat:nth-child(4){border-left-color:var(--bl)}
.stat:nth-child(5){border-left-color:var(--pu)}
.stat:nth-child(6){border-left-color:var(--y)}
.stat:nth-child(7){border-left-color:var(--g)}
.stat::before{content:"";position:absolute;right:-14px;top:-14px;width:54px;height:54px;border-radius:50%;background:var(--pg);opacity:.55}
.stat:active{transform:scale(.97);border-color:var(--p)}
.stat.span2{grid-column:1 / -1}
.stat small{color:var(--m);font-size:12px;font-weight:700;display:flex;justify-content:space-between;align-items:center}
.stat b{display:block;font-size:21px;margin-top:6px;font-weight:800}

.card{background:var(--c);border:1px solid var(--b);border-left:5px solid var(--p);border-radius:20px;padding:16px;margin-bottom:14px;box-shadow:var(--sh)}
.sec{display:flex;justify-content:space-between;align-items:center;font-weight:800;font-size:15px;margin-bottom:10px;gap:8px;flex-wrap:wrap}
.sec a{font-size:12px;color:var(--p);font-weight:700;cursor:pointer}

.jcard{background:var(--c2);border:1px solid var(--b);border-radius:16px;padding:13px 14px;margin-bottom:9px;cursor:pointer;display:flex;justify-content:space-between;align-items:flex-start;gap:10px}
.jcard:last-child{margin-bottom:0}
.inv-badge{display:inline-block;font-size:11px;font-weight:800;background:var(--pg);color:var(--p);padding:2px 8px;border-radius:8px;margin-bottom:4px;border:1px solid rgba(34,197,94,.3)}
.sched-box{background:var(--c2);border:1px solid var(--b);border-radius:14px;padding:12px 14px;margin:12px 0 14px;font-size:13.5px}
.sched-item{padding:4px 0}
.desc-frames{display:grid;gap:8px;margin:10px 0 12px}
.desc-frame{background:var(--c2);border:1px solid var(--p);border-radius:14px;padding:10px 13px;font-size:13.5px}
.tag{font-size:11px;font-weight:800;padding:4px 10px;border-radius:99px;align-self:flex-start;white-space:nowrap;background:var(--pg);color:var(--g)}
.tag.sch{background:rgba(124,58,237,.16);color:var(--pu)}
.tag.hold{background:rgba(245,158,11,.18);color:var(--y)}
.tag.urg{background:rgba(239,68,68,.18);color:var(--r)}
.hist{display:flex;justify-content:space-between;gap:8px;padding:10px 0;border-bottom:1px dashed var(--b);font-size:13px;cursor:pointer}
.hist:last-child{border-bottom:0}
.m{color:var(--m);font-size:13px}
.green{color:var(--g)}.red{color:var(--r)}.amber{color:var(--y)}.blue{color:var(--bl)}.purple{color:var(--pu)}
.big{font-size:25px;font-weight:800}
input,select,textarea{width:100%;padding:11px 13px;margin:4px 0 11px;border:1px solid var(--b);border-radius:14px;background:var(--c2);color:var(--t);font-size:15px;font-family:inherit}
input:focus,select:focus,textarea:focus{outline:none;border-color:var(--p);box-shadow:0 0 0 3px var(--pg)}
input[type=checkbox]{width:auto;margin:0;accent-color:var(--p)}
label{font-size:13px;color:var(--m);font-weight:700}

button,.ib,.btn,.hl-opt,.prem-pick,.pick-trigger,.set-top{
  position:relative;
  transition:transform .14s cubic-bezier(.22,1,.36,1),box-shadow .18s ease,border-color .18s ease,background .18s ease;
}
button:active,.ib:active,.btn:active,.hl-opt:active,.prem-pick:active,.pick-trigger:active,.set-top:active{
  transform:scale(.955);
  box-shadow:0 0 0 3px var(--pg),0 6px 18px var(--pg);
}

.btn{background:linear-gradient(135deg,var(--p),var(--p2));color:#fff;border:0;padding:11px 17px;border-radius:14px;font-size:14px;font-weight:700;margin:4px 4px 4px 0;cursor:pointer;box-shadow:0 8px 20px -6px var(--pg)}
body.d .btn,body.amoled .btn{color:#052e16;font-weight:800}

.ghost{background:var(--ghost-bg) !important;color:var(--ghost-t) !important;border:1.5px solid var(--ghost-b) !important;font-weight:800 !important;box-shadow:none}

.danger{background:var(--r);color:#fff !important}
.warnbtn{background:rgba(245,158,11,.18);color:var(--y);border:1px solid var(--y)}
.ib{background:var(--c2);color:var(--t);border:1px solid var(--b);border-radius:12px;padding:7px 12px;font-size:12px;font-weight:700;cursor:pointer}
.ib.sel{background:var(--p);color:#fff;border-color:var(--p)}
body.d .ib.sel,body.amoled .ib.sel{color:#052e16}
.ib.del{color:var(--r);border-color:var(--r)}
.acts{display:flex;gap:7px;flex-wrap:wrap;margin-top:8px}

.chips{display:flex;gap:7px;overflow-x:auto;padding-bottom:8px;margin-bottom:8px}
.chips .ib{white-space:nowrap;border-radius:14px;padding:8px 14px;background:var(--c);border:1px solid var(--b);border-left:4px solid var(--p)}
.chips .ib.sel{background:var(--p);color:#fff;border-color:var(--p);border-left:4px solid var(--p2)}
body.d .chips .ib.sel,body.amoled .chips .ib.sel{color:#052e16}

.chip-bar{display:flex;gap:7px;flex-wrap:wrap;margin:8px 0}
.chip-bar .ib{border-radius:14px;padding:8px 14px;background:var(--c2);border:1px solid var(--b);border-left:4px solid var(--p)}
.chip-bar .ib.sel{background:var(--p);color:#fff;border-color:var(--p);border-left:4px solid var(--p2)}
body.d .chip-bar .ib.sel,body.amoled .chip-bar .ib.sel{color:#052e16}

.search-bar{display:flex;gap:7px;align-items:center;margin:6px 0 8px}
.search-bar input{margin:0;flex:1}
.s-tool{background:var(--c);color:var(--t);border:1px solid var(--b);border-left:4px solid var(--p);border-radius:14px;padding:10px 12px;font-size:15px;cursor:pointer;flex-shrink:0}
.s-tool:active{border-color:var(--p);background:var(--pg)}
.row{display:flex;justify-content:space-between;align-items:center;gap:8px;padding:9px 0;border-bottom:1px dashed var(--b);flex-wrap:wrap}
.row:last-child{border-bottom:0}
.th{width:58px;height:58px;object-fit:cover;border-radius:12px;margin:4px 4px 0 0;border:1px solid var(--b);cursor:pointer}
.th-wrap{display:flex;flex-wrap:wrap;margin-top:4px}
.crow{display:grid;grid-template-columns:2fr 1fr auto;gap:6px;align-items:center}
.crow input{margin:4px 0}
.hrow{display:grid;grid-template-columns:auto 1fr 110px;gap:8px;align-items:center;padding:7px 0;border-bottom:1px dashed var(--b)}
.hrow input{margin:0}
.chkrow{display:flex;align-items:center;gap:8px;padding:8px 0;border-bottom:1px dashed var(--b);font-size:14px;cursor:pointer}
.chkrow:last-child{border-bottom:0}
.cal{display:grid;grid-template-columns:repeat(7,1fr);gap:4px;margin-bottom:10px}
.wk{font-size:11px;color:var(--m);text-align:center}
.day{border:0;background:var(--c2);color:var(--t);border-radius:10px;padding:8px 0;position:relative;font-size:13px}
.day.sel{background:var(--p);color:#fff;font-weight:700}
body.d .day.sel,body.amoled .day.sel{color:#052e16}
.dot{position:absolute;bottom:3px;left:50%;transform:translateX(-50%);width:5px;height:5px;border-radius:50%;background:var(--g)}
.day.sel .dot{background:#fff}
.cal-h{display:flex;justify-content:space-between;align-items:center;margin-bottom:10px}
.set-top{display:flex;align-items:center;justify-content:space-between;gap:12px;background:var(--c);border:1px solid var(--b);border-left:5px solid var(--p);border-radius:20px;padding:15px 16px;margin-bottom:12px;cursor:pointer;box-shadow:var(--sh)}
.set-top-l{display:flex;align-items:center;gap:12px}
.set-av{width:56px;height:56px;border-radius:50%;object-fit:cover;background:var(--pg);border:2px solid var(--p);display:flex;align-items:center;justify-content:center;font-size:24px;flex-shrink:0}
.plus-av-wrap{position:relative;display:inline-flex;align-items:center;justify-content:center;cursor:pointer}
.plus-badge{position:absolute;bottom:-2px;right:-2px;width:24px;height:24px;border-radius:50%;background:var(--p);color:#fff;font-size:16px;font-weight:800;display:flex;align-items:center;justify-content:center;border:2px solid var(--c);box-shadow:0 2px 8px rgba(0,0,0,.3)}
body.d .plus-badge,body.amoled .plus-badge{color:#052e16}
.set-h{display:flex;align-items:center;gap:9px;margin-bottom:6px}
.set-ico{width:40px;height:40px;border-radius:13px;background:var(--pg);color:var(--p);display:inline-flex;align-items:center;justify-content:center;font-size:18px;flex-shrink:0}
.logo-box{display:flex;align-items:center;gap:14px;background:var(--c2);border:1.5px dashed var(--p);border-radius:16px;padding:12px;margin:6px 0 12px}
.pick-trigger{display:flex;justify-content:space-between;align-items:center;background:var(--c2);border:1px solid var(--p);border-left:4px solid var(--p);border-radius:14px;padding:12px 14px;margin:4px 0 11px;cursor:pointer;font-size:14.5px;font-weight:700;box-shadow:var(--sh)}
.prem-pick{display:flex;align-items:center;justify-content:space-between;gap:12px;background:var(--c2);border:1px solid var(--p);border-left:5px solid var(--p);border-radius:18px;padding:13px 15px;margin:6px 0 12px;cursor:pointer;box-shadow:var(--sh)}
.phone-link{display:inline-flex;align-items:center;gap:6px;background:var(--pg);color:var(--p);border:1px solid rgba(34,197,94,.35);padding:6px 12px;border-radius:12px;text-decoration:none;font-weight:700;font-size:14px}

.about-logo-grid{display:grid;grid-template-columns:repeat(3,1fr);gap:12px;margin-top:10px}
.about-logo-link{display:flex;flex-direction:column;align-items:center;justify-content:center;gap:8px;padding:18px 8px;border-radius:18px;background:var(--c2);border:1px solid var(--b);border-left:4px solid var(--p);text-decoration:none;color:var(--t);font-weight:800;font-size:13px;box-shadow:var(--sh);transition:transform .15s ease,border-color .15s ease}
.about-logo-link:hover{transform:translateY(-2px);border-color:var(--p)}
.about-logo-link svg{width:46px;height:46px}

#modal,#hlpop,#imgpop,#printpop,#qrpop{position:fixed;inset:0;background:rgba(0,0,0,.78);display:none;align-items:flex-start;justify-content:center;overflow:auto;z-index:10;padding:16px}
#hlpop{z-index:15}
#imgpop{z-index:20;align-items:center}
#qrpop{z-index:22;align-items:center}
#printpop{z-index:25;background:rgba(10,15,25,.92);padding:12px;flex-direction:column;justify-content:space-between;align-items:center}
#modal.open,#hlpop.open,#imgpop.open,#qrpop.open{display:flex}
#printpop.open{display:flex}
#mb,#hlb,#qrb{background:var(--c);color:var(--t);width:100%;max-width:520px;border-radius:22px;padding:18px;margin-top:16px;border:1.5px solid var(--p);border-left:6px solid var(--p);box-shadow:0 24px 54px rgba(0,0,0,.55)}
#hlb,#qrb{max-width:420px;margin-top:34px}
#mb h3,#hlb h3,#qrb h3{margin:0 0 12px;padding-bottom:9px;border-bottom:1px solid var(--b);display:flex;align-items:center;gap:8px;font-size:17px;font-weight:800}
#imgpop img{max-width:95vw;max-height:85vh;border-radius:16px;border:2px solid var(--p)}
.qr-cam-box{position:relative;width:100%;aspect-ratio:1/1;max-height:280px;background:#000;border-radius:16px;overflow:hidden;border:2px solid var(--p);margin-bottom:10px;display:flex;align-items:center;justify-content:center}
.qr-cam-box video{width:100%;height:100%;object-fit:cover}
.qr-frame{position:absolute;width:66%;height:66%;border:2.5px solid #22c55e;border-radius:16px;box-shadow:0 0 0 999px rgba(0,0,0,.42);pointer-events:none}

/* প্রিন্ট শিট ডার্ক/AMOLED ও লাইট উভয় মোডেই স্পষ্ট কন্ট্রাস্ট সহ */
.print-sheet{background:#ffffff;color:#0f172a;width:100%;max-width:740px;border-radius:18px;padding:18px;margin:6px auto 14px;box-shadow:0 20px 50px rgba(0,0,0,.55);flex:1;overflow:auto}
.print-sheet,.print-sheet *{color:#0f172a}
.print-sheet.mode-a4{max-width:920px;padding:22px}
.print-sheet.mode-thermal{max-width:340px;padding:12px;font-size:12px}
.print-bar{position:sticky;bottom:0;z-index:2;display:flex;justify-content:center;align-items:center;gap:10px;flex-wrap:wrap;width:100%;max-width:740px;padding:12px 14px;border-radius:18px;background:#111927;color:#f8fafc;border:1.5px solid #22c55e;box-shadow:0 -8px 28px rgba(0,0,0,.55)}
body.amoled .print-bar{background:#09090b;color:#ffffff;border-color:#4ade80}
.hl-opt{display:flex;justify-content:space-between;align-items:center;width:100%;text-align:left;padding:12px 14px;margin-bottom:8px;background:var(--c2);color:var(--t);border:1px solid var(--b);border-left:4px solid var(--p);border-radius:14px;font-size:15px;font-weight:600;cursor:pointer}
.hl-opt.active{background:var(--pg);border-color:var(--p);color:var(--p);font-weight:800}
.box-note{background:var(--c2);border-left:4px solid var(--y);padding:9px 11px;border-radius:10px;margin:8px 0;font-size:13px}
.alert{background:#fef3c7;color:#78350f;border-left:4px solid #d97706;border-radius:12px;padding:10px;margin-bottom:8px;cursor:pointer}
.alert.warn{background:#fee2e2;color:#7f1d1d;border-left-color:#dc2626}
.d .alert,.amoled .alert{background:#451a03;color:#fde68a;border:1px solid #92400e;border-left:4px solid #f59e0b}
.d .alert.warn,.amoled .alert.warn{background:#450a0a;color:#fecaca;border:1px solid #991b1b;border-left:4px solid #ef4444}
.toast{position:fixed;left:50%;bottom:96px;transform:translateX(-50%);background:var(--c);color:var(--t);border:1.5px solid var(--p);border-left:5px solid var(--p);padding:10px 18px;border-radius:99px;z-index:30;font-size:14px;font-weight:700;white-space:nowrap;box-shadow:0 8px 24px rgba(0,0,0,.35)}
@media print{
  @page{margin:10mm}
  body > *:not(#printpop){display:none !important}
  #printpop{position:static !important;display:block !important;background:#fff !important;padding:0 !important;overflow:visible !important}
  .print-sheet,.print-sheet.mode-a4,.print-sheet.mode-thermal{background:#ffffff !important;color:#0f172a !important;box-shadow:none !important;max-width:100% !important;width:100% !important;margin:0 !important;padding:6px !important;border-radius:0 !important;overflow:visible !important}
  .print-bar{display:none !important}
}
</style>
</head>
<body>
<header id="hdr"></header>
<main id="app"></main>
<nav id="nav"></nav>
<div id="modal"><div id="mb"></div></div>
<div id="hlpop"><div id="hlb"></div></div>
<div id="imgpop" onclick="closeImgPop()"><img id="imgv"></div>
<div id="qrpop"><div id="qrb"></div></div>
<div id="printpop"><div id="printb" class="print-sheet mode-a4"></div><div id="printbar" class="print-bar"></div></div>

<input type="file" id="native_media_inp" accept="image/*,video/*,application/pdf,*/*" style="display:none">
<input type="file" id="native_cam_inp" accept="image/*" capture="environment" style="display:none">

<script>
function detectRuntimeVersion(){
  try{
    if(window.Android&&typeof window.Android.getAppVersion==="function"){
      const v=String(window.Android.getAppVersion()||"").trim();
      if(v)return v.startsWith("v")?v:"v"+v;
    }
    if(window.APP_BUILD_VERSION)return String(window.APP_BUILD_VERSION);
    const meta=document.querySelector('meta[name="app-build"]')?.content?.trim();
    if(meta&&meta!=="auto")return meta;
    const lm=new Date(document.lastModified||Date.now());
    const yy=String(lm.getFullYear()).slice(-2);
    const mm=String(lm.getMonth()+1).padStart(2,"0");
    const dd=String(lm.getDate()).padStart(2,"0");
    return `v${yy}.${mm}.${dd}`;
  }catch(e){
    return "v1.0";
  }
}

function nextInv(){
  const maxNum=db.jobs.reduce((m,j,idx)=>{
    const raw=String(j.invoiceNo||"").trim();
    const match=raw.match(/(\d+)$/);
    const num=match?Number(match[1]):(idx+1);
    return Math.max(m,num);
  },0);
  return "INV-"+(maxNum+1);
}

function formatInvDisplay(inv){
  const s=String(inv||"").trim();
  if(!s)return "";
  const m=s.match(/^(.*?)[-_ ]*0*(\d+)$/);
  if(m){
    const prefix=(m[1]||"INV").trim().toUpperCase().replace(/^INVOICE$/,"INV");
    return `${prefix}-${Number(m[2])}`;
  }
  return s;
}

const KEY="aajker_kaj_v8";
const L={
bn:{
  app:"আজকের কাজ",home:"হোম",jobs:"কাজ",helpers:"কর্মী",pdf:"PDF",settings:"সেটিংস",
  aboutSec:"About",
  stOffline:"Offline",stSyncing:"Synced",stComplete:"Synced Complete",
  done:"সম্পন্ন কাজ",sched:"কাজের শিডিউল",schedTag:"শিডিউল",hold:"সাময়িক বন্ধ",holdTag:"সাময়িক বন্ধ",
  urgent:"জরুরি কাজ",urgTag:"জরুরি",
  hist:"সাম্প্রতিক কার্যক্রম (৭ দিন)",allHist:"সব হিসটোরি",
  tc:"মোট চুক্তি",ta:"মোট অগ্রিম",td:"মোট বকেয়া",act:"চলমান কাজ",
  nj:"নতুন কাজ",nh:"কর্মী",adv:"অগ্রিম",att:"হাজিরা",
  newJob:"+ যোগ করুন",newH:"+ যোগ করুন",
  invNo:"ইনভয়েস নম্বর",
  client:"ক্লায়েন্টের নাম",addr:"ঠিকানা",phone:"ফোন নম্বর",desc:"কাজের বিবরণ",
  pickDescBtn:"কাজের বিবরণের তালিকা থেকে বেছে নিন",
  addQuickDesc:"+ যোগ করুন",quickDescPh:"নতুন কাজের বিবরণ লিখুন",
  customDescLbl:"আলাদা কাজের বিবরণ (ঐচ্ছিক / এই কাজের জন্য)",
  customDescPh:"তালিকার বাইরে আলাদা কিছু লিখতে চাইলে এখানে লিখুন",
  sd:"কোন দিন থেকে কাজ শুরু",tm:"সময়",rem:"রিমাইন্ডার (ঐচ্ছিক)",hc:"কর্মী সংখ্যা (০–২০)",hc2:"মোট কর্মী",
  head:"কাজের চুক্তির বিবরণ",addBtn:"+ যোগ করুন",pickHead:"সেভ করা কাজের চুক্তি থেকে বেছে নিন",writeNew:"অথবা নিচে নতুন করে লিখুন",
  amt:"টাকা",save:"সেভ",cancel:"বাতিল",edit:"এডিট",del:"ডিলিট",back:"← ফিরে যান",
  extra:"নতুন কাজ (চুক্তির পর)",tot:"মোট",paid:"অগ্রিম",due:"বকেয়া",
  photo:"+ ছবি / ফাইল যুক্ত করুন",
  start:"কাজ শুরু",fin:"কাজ সম্পন্ন ও হস্তান্তর",note:"নোট / বিবরণ",
  holdBtn:"সাময়িক বন্ধ করুন",resumeBtn:"আবার চালু করুন",holdReason:"কেন সাময়িক বন্ধ রাখা হচ্ছে? (নোট)",
  matUsed:"সাইটে লাগা মালামালের তালিকা",
  matOwn:"নিজের টাকায় আনা মালামাল (আদায়যোগ্য)",
  matList:"মালামালের লিস্ট ও পরিমাণ",matPrice:"মোট দাম (টাকা)",matCollect:"মালামাল বাবদ আদায়যোগ্য",
  payMethod:"পেমেন্টের ধরন",pmCash:"ক্যাশ",pmBkash:"বিকাশ",pmNagad:"নগদ",pmRocket:"রকেট",pmBank:"ব্যাংক",addPayMethod:"+ যোগ করুন",newPayTitle:"নতুন পেমেন্ট মাধ্যম",
  hPayAdd:"+ যোগ করুন",hPaid:"পরিশোধিত",hDue:"বকেয়া পাওনা",hPayHist:"কর্মীকে টাকা দেওয়ার হিসাব",
  roster:"কর্মী ও কাজের দিন",sel:"কোন কোন কর্মী গেছে",
  dRate:"দৈনিক হাজিরা (টাকা)",pay:"মোট পাওনা",daysL:"মোট দিন",
  name:"আপনার নাম",role:"পদবি / পেশা",comp:"কোম্পানি বা প্রতিষ্ঠানের নাম",
  phone2:"ফোন নম্বর ২ (ঐচ্ছিক)",email:"ইমেইল (ঐচ্ছিক)",
  work:"সেবাসমূহ / কাজের বিবরণ",extraNote:"বিশেষ দ্রষ্টব্য / অতিরিক্ত তথ্য (ঐচ্ছিক)",logo:"প্রোফাইল ছবি / লোগো",
  prof:"মাই অ্যাকাউন্ট (ব্যক্তিগত তথ্য)",profSub:"নাম, ফোন ও ইমেইল দেখতে বা পরিবর্তন করতে ট্যাপ করুন",
  bizProf:"বিজনেস প্রোফাইল (ব্যবসার তথ্য)",bizSub:"কোম্পানি, লোগো, ঠিকানা ও সেবাসমূহ সেট করুন",
  prefSec:"অ্যাপের ধরন ও ভাষা",prefSub:"ভাষা ও কালার থিম পরিবর্তন করতে ট্যাপ করুন",
  bakSec:"ডেটা ব্যাকআপ",bakSub:"নিরাপদ রাখার জন্য ফাইল ডাউনলোড করুন",
  restSec:"ডেটা রিস্টোর",restSub:"ফাইল বা লেখা পেস্ট করে আগের ডেটা ফেরান",
  lang:"ভাষা",theme:"থিম",sys:"সিস্টেম",light:"লাইট",dark:"ডার্ক",amoled:"AMOLED ডার্ক",
  alerts:"রিমাইন্ডার ও এলার্ট",miss:"সতর্কবার্তা",missed:"করা হয়নি",noItems:"কিছু নেই",
  search:"খুঁজুন: ইনভয়েস, নাম, ফোন বা ঠিকানা",voiceSearch:"ভয়েস সার্চ",qrScan:"QR স্ক্যান",galleryPick:"গ্যালারি / ফাইল",
  voiceNoSupport:"মাইক্রোফোন অনুমতি প্রয়োজন",
  micDenied:"মাইক্রোফোন অনুমতি প্রয়োজন",
  openAppSettingsBtn:"অ্যাপ সেটিংস খুলুন",
  voiceListening:"কথা বলুন...",
  qrTitle:"QR কোড স্ক্যান",
  qrCamActive:"ক্যামেরা ফ্রেমের ভেতর QR কোড ধরুন...",
  qrCamErr:"ক্যামেরা অনুমতি প্রয়োজন",
  qrOpenBtn:"খুঁজুন / খুলুন",qrNotFound:"কাজ পাওয়া যায়নি",
  galleryTitle:"প্রমাণস্বরূপ ছবি / ভিডিও / ফাইল",
  galleryHint:"শেয়ার শিট বা ফাইল পিকার থেকে ছবি, ভিডিও বা ডকুমেন্ট বেছে নিন",
  galleryOpenBtn:"📁 গ্যালারি / শেয়ার শিট খুলুন",
  gallerySaveToJob:"কাজে প্রমাণ হিসেবে যুক্ত করুন",
  print:"প্রিন্ট / PDF",printNow:"প্রিন্ট করুন",shareNow:"শেয়ার",closePrint:"বন্ধ করুন",
  paperMode:"পেপার সাইজ",paperA4:"A4 প্রিন্ট",paperThermal:"থার্মাল প্রিন্ট",
  day:"এক দিন",m3:"৩ দিন",m1:"১ মাস",
  prev:"‹ আগের মাস",next:"পরের মাস ›",goT:"আজ",noDay:"এই দিনে কিছু নেই",rem2:"রিমাইন্ডার",
  resch:"তারিখ/সময় বদলান",apply:"ঠিক করুন",saved:"সেভ হয়েছে",deleted:"মুছে ফেলা হয়েছে",copied:"ঠিকানা কপি হয়েছে",
  confirm:"মুছে ফেলতে চান?",noH:"আগে কর্মী যুক্ত করুন",needC:"ক্লায়েন্টের নাম লিখুন",needH:"বিবরণ লিখুন",
  needN:"নাম লিখুন",needHelp:"অন্তত একজন কর্মী বাছাই করুন",needMat:"মালামালের বিবরণ লিখুন",
  people:"জন",add:"যুক্ত করুন",date:"তারিখ",scope:"কী প্রিন্ট করবেন?",cl:"ক্লায়েন্ট",hl:"কর্মী",both:"দুটোই",all:"সব",
  pickClBtn:"ক্লায়েন্ট বাছাই করুন",pickHlBtn:"কর্মী বাছাই করুন",
  fAct:"চলমান",fSch:"শিডিউল",fHold:"সাময়িক বন্ধ",fDue:"বকেয়া",fDone:"সম্পন্ন",
  contract:"কাজের চুক্তি",hds:"সেভ করা কাজের চুক্তি",hdsSub:"সেভ করা চুক্তির তালিকা দেখতে বা যুক্ত করতে ট্যাপ করুন",addHd:"+ যোগ করুন",
  descs:"সেভ করা কাজের বিবরণ",descsSub:"সেভ করা বিবরণের তালিকা দেখতে বা যুক্ত করতে ট্যাপ করুন",addDesc:"+ যোগ করুন",
  bak:"ব্যাকআপ ডাউনলোড",rest:"ব্যাকআপ রিস্টোর",restPick:"ফাইল থেকে ব্যাকআপ বেছে নিন",
  restPaste:"অথবা ব্যাকআপ ফাইলের লেখা এখানে পেস্ট করুন",restBtn:"রিস্টোর করুন",restSel:"বেছে নেওয়া ফাইল",
  restEmpty:"আগে ফাইল বেছে নিন বা লেখা পেস্ট করুন",restOk:"ডেটা রিস্টোর হয়েছে",restBad:"এটি সঠিক ব্যাকআপ ফাইল নয়",
  restConfirm:"বর্তমান সব ডেটা বদলে ব্যাকআপের ডেটা বসবে। চালিয়ে যাবেন?",
  pdfFields:"প্রিন্টে কী কী যাবে",profFixed:"মাই অ্যাকাউন্ট ও বিজনেস প্রোফাইলের তথ্য মিলে উপরে প্রিন্ট কার্ড ও নিচের কর্নারে QR কোড বসবে",
  dlHint:"ফাইল ডাউনলোড হয়েছে, খুলে প্রিন্ট করুন",gM:"শুভ সকাল",gA:"শুভ দুপুর",gE:"শুভ সন্ধ্যা",
  wds:["রবি","সোম","মঙ্গল","বুধ","বৃহ","শুক্র","শনি"],pickJob:"কোন কাজ?",copyAddr:"ঠিকানা কপি",
  srvTitle:"সেবা সমূহ",viewAll:"বিস্তারিত দেখুন ›"
},
en:{
  app:"Aajker Kaj",home:"Home",jobs:"Jobs",helpers:"Workers",pdf:"PDF",settings:"Settings",
  aboutSec:"About",
  stOffline:"Offline",stSyncing:"Synced",stComplete:"Synced Complete",
  done:"Completed Jobs",sched:"Job Schedule",schedTag:"Scheduled",hold:"On Hold",holdTag:"On Hold",
  urgent:"Urgent Job",urgTag:"Urgent",
  hist:"Recent (7 days)",allHist:"All history",
  tc:"Total Contract",ta:"Total Advance",td:"Total Due",act:"Active Jobs",
  nj:"New job",nh:"Worker",adv:"Advance",att:"Attendance",
  newJob:"+ Add",newH:"+ Add",
  invNo:"Invoice No.",
  client:"Client name",addr:"Address",phone:"Phone",desc:"Job description",
  pickDescBtn:"Choose from saved descriptions",
  addQuickDesc:"+ Add",quickDescPh:"Type new description",
  customDescLbl:"Separate Job Description (Optional / For this job)",
  customDescPh:"Write separate custom details here if needed",
  sd:"Start date",tm:"Time",rem:"Reminder (optional)",hc:"Worker count (0–20)",hc2:"Total workers",
  head:"Contract item",addBtn:"+ Add",pickHead:"Choose from saved contract items",writeNew:"Or type a new one below",
  amt:"Amount",save:"Save",cancel:"Cancel",edit:"Edit",del:"Delete",back:"← Back",
  extra:"Extra work",tot:"Total",paid:"Advance",due:"Due",
  photo:"+ Add Photo / File",
  start:"Work started",fin:"Completed & Handed Over",note:"Note / Details",
  holdBtn:"Put On Hold",resumeBtn:"Resume Work",holdReason:"Reason for putting on hold? (Note)",
  matUsed:"Materials Used on Site",
  matOwn:"Self-Funded Materials (Collectible)",
  matList:"Material list & quantity",matPrice:"Total Price",matCollect:"Collectible for Materials",
  payMethod:"Payment method",pmCash:"Cash",pmBkash:"bKash",pmNagad:"Nagad",pmRocket:"Rocket",pmBank:"Bank",addPayMethod:"+ Add",newPayTitle:"New Payment Method",
  hPayAdd:"+ Add",hPaid:"Paid",hDue:"Balance Due",hPayHist:"Worker Payment History",
  roster:"Workers & Work Days",sel:"Workers who went",
  dRate:"Daily wage",pay:"Total payable",daysL:"Total days",
  name:"Your Name",role:"Title / Role",comp:"Company / Business Name",
  phone2:"Phone 2 (optional)",email:"Email (optional)",
  work:"Services / Work Details",extraNote:"Special Note (optional)",logo:"Profile Photo / Logo",
  prof:"My Account (Personal Info)",profSub:"Tap to view or edit name, phone & email",
  bizProf:"Business Profile (Business Info)",bizSub:"Set company, logo, address & services",
  prefSec:"Appearance & Language",prefSub:"Tap to change language & color theme",
  bakSec:"Data Backup",bakSub:"Download a backup file for safety",
  restSec:"Restore Data",restSub:"Restore from file or pasted text",
  lang:"Language",theme:"Theme",sys:"System",light:"Light",dark:"Dark",amoled:"AMOLED Dark",
  alerts:"Reminders & Alerts",miss:"Warnings",missed:"Not done",noItems:"Nothing yet",
  search:"Search: invoice, name, phone or address",voiceSearch:"Voice Search",qrScan:"QR Scan",galleryPick:"Gallery / Files",
  voiceNoSupport:"Microphone permission required",
  micDenied:"Microphone permission required",
  openAppSettingsBtn:"Open App Settings",
  voiceListening:"Listening...",
  qrTitle:"QR Code Scan",
  qrCamActive:"Point camera at QR code...",
  qrCamErr:"Camera permission required",
  qrOpenBtn:"Find / Open",qrNotFound:"No matching job found",
  galleryTitle:"Proof Photo / Video / File",
  galleryHint:"Choose a photo, video, or document from share sheet / file picker",
  galleryOpenBtn:"📁 Open Gallery / Share Sheet",
  gallerySaveToJob:"Attach as proof to a job",
  print:"Print / PDF",printNow:"Print",shareNow:"Share",closePrint:"Close",
  paperMode:"Paper Size",paperA4:"A4 Print",paperThermal:"Thermal Print",
  day:"One day",m3:"3 days",m1:"1 month",
  prev:"‹ Prev",next:"Next ›",goT:"Today",noDay:"Nothing on this day",rem2:"Reminder",
  resch:"Change date/time",apply:"Apply",saved:"Saved",deleted:"Deleted",copied:"Address copied",
  confirm:"Delete this item?",noH:"Add a worker first",needC:"Enter client name",needH:"Enter details",
  needN:"Enter a name",needHelp:"Select a worker",needMat:"Enter material details",
  people:"",add:"Add",date:"Date",scope:"What to print?",cl:"Client",hl:"Worker",both:"Both",all:"All",
  pickClBtn:"Select Clients",pickHlBtn:"Select Workers",
  fAct:"Active",fSch:"Scheduled",fHold:"On Hold",fDue:"Due",fDone:"Completed",
  contract:"Contract",hds:"Saved Contract Items",hdsSub:"Tap to view or add contract items",addHd:"+ Add",
  descs:"Saved Descriptions",descsSub:"Tap to view or add descriptions",addDesc:"+ Add",
  bak:"Download backup",rest:"Restore backup",restPick:"Choose backup file from device",
  restPaste:"Or paste the backup file's text here",restBtn:"Restore",restSel:"Selected file",
  restEmpty:"Choose a file or paste the text first",restOk:"Data restored",restBad:"This is not a valid backup file",
  restConfirm:"All current data will be replaced by the backup. Continue?",
  pdfFields:"What to include",profFixed:"My Account & Business Profile info combine in the top card with QR code at bottom corner",
  dlHint:"File downloaded, open and print",gM:"Good morning",gA:"Good afternoon",gE:"Good evening",
  wds:["Sun","Mon","Tue","Wed","Thu","Fri","Sat"],pickJob:"Which job?",copyAddr:"Copy Address",
  srvTitle:"Services",viewAll:"View details ›"
}
};

function defaults(){
  return{
    lang:"bn",theme:"dark",
    profile:{name:"",role:"",company:"",address:"",phone:"",phone2:"",email:"",work:"",extraNote:"",logo:""},
    payMethods:["ক্যাশ","বিকাশ","নগদ","রকেট","ব্যাংক"],
    headlines:[],descriptions:[],helpers:[],helperPayments:[],jobs:[]
  }
}
function load(){
  let d={};
  try{d=JSON.parse(localStorage.getItem(KEY))||JSON.parse(localStorage.getItem("aajker_kaj_v7"))||JSON.parse(localStorage.getItem("aajker_kaj_v6"))||JSON.parse(localStorage.getItem("aajker_kaj_v5"))||JSON.parse(localStorage.getItem("aajker_kaj_v4"))||JSON.parse(localStorage.getItem("aajker_kaj_v3"))||{}}catch(e){}
  const base=Object.assign(defaults(),d);
  base.profile=Object.assign(defaults().profile,d.profile||{});
  if(!Array.isArray(base.payMethods)||!base.payMethods.length)base.payMethods=["ক্যাশ","বিকাশ","নগদ","রকেট","ব্যাংক"];
  if(!Array.isArray(base.headlines))base.headlines=[];
  if(!Array.isArray(base.descriptions))base.descriptions=[];
  if(!Array.isArray(base.helperPayments))base.helperPayments=[];
  base.jobs.forEach((j,idx)=>{
    if(!j.invoiceNo)j.invoiceNo="INV-"+(idx+1);
    else j.invoiceNo=formatInvDisplay(j.invoiceNo);
    if(!Array.isArray(j.materialsUsed))j.materialsUsed=[];
    if(!Array.isArray(j.materialsOwn))j.materialsOwn=[];
    if(!Array.isArray(j.descItems))j.descItems=[];
    if(typeof j.customDesc!=="string")j.customDesc="";
  });
  return base;
}

let syncState=navigator.onLine?"complete":"offline";
let syncTimer=null;

function setSyncState(nextState){
  syncState=nextState;
  updateHeaderSyncBadge();
}

function triggerSyncCycle(){
  if(!navigator.onLine){
    setSyncState("offline");
    return;
  }
  setSyncState("syncing");
  clearTimeout(syncTimer);
  syncTimer=setTimeout(()=>{
    setSyncState(navigator.onLine?"complete":"offline");
  },700);
}

function save(){
  localStorage.setItem(KEY,JSON.stringify(db));
  triggerSyncCycle();
}

let db=load(), view="home", cur=null, sumType="due";
let cY=null, cM=null, cSel=null, cRange="month";
let q="", jFilter="all", hq="", pScope="client", selJobIds=[], selHelperIds=[], pf={};
let printPaper="a4";
let popTarget=null, nativeCb=null, draftDescItems=[], draftPayMethod="ক্যাশ";
let ignoreNextPopState=false;
let qrStream=null, qrScanActive=false;

const BN_DIGITS=["০","১","২","৩","৪","৫","৬","৭","৮","৯"];
const EN_DIGITS=["0","1","2","3","4","5","6","7","8","9"];
const toBnDigits=s=>String(s??"").replace(/[0-9]/g,d=>BN_DIGITS[Number(d)]);
const toEnDigits=s=>String(s??"").replace(/[০-৯]/g,d=>EN_DIGITS[BN_DIGITS.indexOf(d)]);
const fmtNum=v=>db.lang==="bn"?toBnDigits(v):toEnDigits(v);

const t=k=>(L[db.lang]||L.en)[k]??k;
const $=id=>document.getElementById(id);
const v=id=>$(id).value.trim();
const numVal=id=>Number(toEnDigits($(id).value))||0;
const uid=()=>Date.now().toString(36)+Math.random().toString(36).slice(2,6);
const esc=s=>String(s??"").replace(/[&<>"']/g,c=>({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c]));
const sum=(a,f)=>(a||[]).reduce((s,x)=>s+(Number(f(x))||0),0);
const loc=()=>db.lang==="bn"?"bn-BD":"en-US";
const money=n=>fmtNum(Number(n||0).toLocaleString("en-US"));
const pad=n=>String(n).padStart(2,"0");
const ds=d=>d.getFullYear()+"-"+pad(d.getMonth()+1)+"-"+pad(d.getDate());
const today=()=>ds(new Date());
const addD=(s,n)=>{const d=new Date(s+"T00:00");d.setDate(d.getDate()+n);return ds(d)};
const nowL=()=>{const d=new Date();d.setMinutes(d.getMinutes()-d.getTimezoneOffset());return d.toISOString().slice(0,16)};
const fd=s=>{if(!s)return"";const raw=new Date(s+"T00:00").toLocaleDateString(loc(),{day:"numeric",month:"short",year:"numeric"});return fmtNum(raw)};
const wdName=s=>s?new Date(s+"T00:00").toLocaleDateString(loc(),{weekday:"long"}):"";
const fdt=s=>{if(!s)return"";const raw=new Date(s).toLocaleString(loc(),{dateStyle:"medium",timeStyle:"short"});return fmtNum(raw)};

const jMatOwn=j=>sum(j.materialsOwn,x=>x.amount);
const jT=j=>sum(j.contract,x=>x.amount)+sum(j.extras,x=>x.amount)+jMatOwn(j);
const jP=j=>sum(j.advances,x=>x.amount);
const jD=j=>jT(j)-jP(j);
const rP=e=>sum(e.helpers,h=>h.rate);
const find=id=>db.jobs.find(j=>j.id===id);
const hOf=id=>db.helpers.find(h=>h.id===id)||{name:"-",address:"",phone:"",rate:0};
const greet=()=>{const h=new Date().getHours();return h<12?t("gM"):h<17?t("gA"):t("gE")};

function applyThemeClass(){
  if(db.theme==="amoled")document.body.className="amoled";
  else if(db.theme==="dark"||(db.theme==="sys"&&matchMedia("(prefers-color-scheme: dark)").matches))document.body.className="d";
  else document.body.className="";
}

function localizeInputDigits(el){
  if(!el)return;
  const cleaned=toEnDigits(el.value).replace(/[^0-9.]/g,"");
  const parts=cleaned.split(".");
  const norm=parts.length>1?parts[0]+"."+parts.slice(1).join(""):parts[0];
  el.value=fmtNum(norm);
}

function updateHeaderSyncBadge(){
  const badge=$("syncBadge");
  if(!badge)return;
  const effective=!navigator.onLine?"offline":syncState;
  badge.className="sync-pill st-"+effective;
  const lbl=effective==="offline"?t("stOffline"):effective==="syncing"?t("stSyncing"):t("stComplete");
  badge.innerHTML=`<span class="sync-dot" aria-hidden="true"></span><span>${esc(lbl)}</span>`;
}

function isScheduled(j){
  if(j.done||j.onHold||j.started||!j.startDate)return false;
  const startDt=new Date(j.startDate+"T"+(j.startTime||"00:00"));
  return startDt.getTime()>Date.now();
}
const isOnHold=j=>!j.done&&!!j.onHold;
const isActiveJob=j=>!j.done&&!j.onHold&&!isScheduled(j);

function statusTag(j){
  if(j.done)return `<span class="tag">${t("fin")}</span>`;
  if(isOnHold(j))return `<span class="tag hold">${t("holdTag")}</span>`;
  if(isScheduled(j))return `<span class="tag sch">${t("schedTag")}</span>`;
  if(j.urgent)return `<span class="tag urg">${t("urgTag")}</span>`;
  return "";
}

function toast(m){const d=document.createElement("div");d.className="toast";d.textContent="✦ "+m;document.body.appendChild(d);setTimeout(()=>d.remove(),2400)}
function showImg(src){$("imgv").src=src;$("imgpop").classList.add("open")}
function closeImgPop(){$("imgpop").classList.remove("open")}
function copyTxt(txt){navigator.clipboard&&navigator.clipboard.writeText(txt);toast(t("copied"))}

function openAppPermissionSettings(){
  try{
    if(window.Android&&typeof window.Android.openAppSettings==="function"){
      window.Android.openAppSettings();
      return;
    }
    if(window.Android&&typeof window.Android.openSettings==="function"){
      window.Android.openSettings();
      return;
    }
  }catch(e){}
  toast(t("openAppSettingsBtn"));
}

function dialPhoneNumber(rawPhone,ev){
  if(ev)ev.preventDefault();
  const clean=toEnDigits(String(rawPhone||"")).replace(/[^\d+]/g,"");
  if(!clean)return;
  try{
    if(window.Android&&typeof window.Android.dialNumber==="function"){
      window.Android.dialNumber(clean);
      return;
    }
  }catch(e){}
  const a=document.createElement("a");
  a.href="tel:"+clean;
  a.style.display="none";
  document.body.appendChild(a);
  a.click();
  setTimeout(()=>a.remove(),150);
}

function safeHistoryBack(){
  if(history.length>1){
    ignoreNextPopState=true;
    history.back();
    setTimeout(()=>{ignoreNextPopState=false},200);
  }
}

function modal(h){
  $("mb").innerHTML=h;$("modal").classList.add("open");
}
function closeModal(){
  closeListPop(false);
  $("modal").classList.remove("open");
}
function closePrintPop(){
  $("printpop").classList.remove("open");
}
function closeQrPop(){
  qrScanActive=false;
  if(qrStream){try{qrStream.getTracks().forEach(tr=>tr.stop())}catch(e){}qrStream=null}
  $("qrpop").classList.remove("open");
}
$("modal").onclick=e=>{if(e.target.id==="modal")closeModal()};
$("hlpop").onclick=e=>{if(e.target.id==="hlpop")closeListPop()};
$("printpop").onclick=e=>{if(e.target.id==="printpop")closePrintPop()};
$("qrpop").onclick=e=>{if(e.target.id==="qrpop")closeQrPop()};

function openHeadPop(inp){
  if(!db.headlines.length)return;
  popTarget=inp;
  $("hlb").innerHTML=`<h3>✦ ${t("pickHead")}</h3>
  ${db.headlines.map((h,i)=>`<button type="button" class="hl-opt" onclick="pickHeadItem(${i})"><span>${esc(h)}</span><span>›</span></button>`).join("")}
  <p class="m">${t("writeNew")}</p>
  <button type="button" class="btn ghost" onclick="closeListPop(true)">${t("cancel")}</button>`;
  $("hlpop").classList.add("open");
}
function pickHeadItem(i){
  if(popTarget){popTarget.value=db.headlines[i]||"";popTarget.focus()}
  closeListPop();
}
function closeListPop(focusInp=false){
  $("hlpop").classList.remove("open");
  if(focusInp&&popTarget){popTarget.dataset.skip="1";popTarget.focus()}
}
function headFocus(el){
  if(el.dataset.skip==="1"){el.dataset.skip="";return}
  if(db.headlines.length)openHeadPop(el);
}

function openDescPickerPop(){
  const curSet=new Set(draftDescItems);
  $("hlb").innerHTML=`<h3>✦ ${t("desc")}</h3>
  <div style="max-height:260px;overflow:auto;margin-bottom:10px">
    ${db.descriptions.map(dItem=>`<label class="chkrow"><input type="checkbox" class="dp_chk" value="${esc(dItem)}" ${curSet.has(dItem)?"checked":""}><span>${esc(dItem)}</span></label>`).join("")||`<p class="m">${t("noItems")}</p>`}
  </div>
  <div style="display:flex;gap:6px;align-items:center;margin-bottom:10px">
    <input id="dp_new_inp" style="margin:0;flex:1" placeholder="${t("quickDescPh")}">
    <button type="button" class="ib sel" onclick="addQuickDescInPop()">${t("addQuickDesc")}</button>
  </div>
  <button type="button" class="btn" onclick="applyDescPickerPop()">${t("apply")}</button>
  <button type="button" class="btn ghost" onclick="closeListPop()">${t("cancel")}</button>`;
  $("hlpop").classList.add("open");
}
function addQuickDescInPop(){
  const val=$("dp_new_inp").value.trim();
  if(!val){toast(t("needH"));return}
  if(!db.descriptions.includes(val))db.descriptions.push(val);
  save();
  const checked=[...document.querySelectorAll(".dp_chk:checked")].map(x=>x.value);
  if(!checked.includes(val))checked.push(val);
  draftDescItems=checked;
  openDescPickerPop();
  toast(t("saved"));
}
function applyDescPickerPop(){
  draftDescItems=[...document.querySelectorAll(".dp_chk:checked")].map(x=>x.value);
  if($("desc_pick_lbl"))$("desc_pick_lbl").textContent=draftDescItems.length?draftDescItems.join(" • "):t("pickDescBtn");
  closeListPop();
}

function openHelperCountPop(){
  const curVal=Number($("jh")?.value??1);
  $("hlb").innerHTML=`<h3>✦ ${t("hc")}</h3>
  <div style="display:grid;grid-template-columns:repeat(4,1fr);gap:8px;margin-bottom:12px">
    ${Array.from({length:21},(_,i)=>`<button type="button" class="hl-opt ${curVal===i?'active':''}" style="justify-content:center;margin:0;padding:10px 4px" onclick="selectHelperCount(${i})">${fmtNum(i)}</button>`).join("")}
  </div>
  <button type="button" class="btn ghost" onclick="closeListPop()">${t("cancel")}</button>`;
  $("hlpop").classList.add("open");
}
function selectHelperCount(n){
  if($("jh"))$("jh").value=String(n);
  if($("jh_lbl"))$("jh_lbl").textContent=fmtNum(n)+" "+t("people");
  closeListPop();
}

function openPayMethodPop(){
  const ms=db.payMethods.includes(draftPayMethod)?db.payMethods:[...(draftPayMethod?[draftPayMethod]:[]),...db.payMethods];
  $("hlb").innerHTML=`<h3>✦ ${t("payMethod")}</h3>
  <div style="max-height:260px;overflow:auto;margin-bottom:10px">
    ${ms.map(m=>`<button type="button" class="hl-opt ${draftPayMethod===m?'active':''}" onclick="selectPayMethod('${esc(m)}')"><span>${esc(m)}</span><span>${draftPayMethod===m?'✓':'›'}</span></button>`).join("")}
  </div>
  <div style="display:flex;gap:6px;align-items:center;margin-bottom:10px">
    <input id="npm_inp" style="margin:0;flex:1" placeholder="${t("newPayTitle")}">
    <button type="button" class="ib sel" onclick="confirmNewPayMethod()">${t("addPayMethod")}</button>
  </div>
  <button type="button" class="btn ghost" onclick="closeListPop()">${t("cancel")}</button>`;
  $("hlpop").classList.add("open");
}
function selectPayMethod(m){
  draftPayMethod=m;
  if($("im"))$("im").value=m;
  if($("im_lbl"))$("im_lbl").textContent=m;
  closeListPop();
}
function confirmNewPayMethod(){
  const val=$("npm_inp").value.trim();
  if(!val){toast(t("needN"));return}
  if(!db.payMethods.includes(val))db.payMethods.push(val);
  save();
  draftPayMethod=val;
  if($("im"))$("im").value=val;
  if($("im_lbl"))$("im_lbl").textContent=val;
  closeListPop();
  toast(t("saved"));
}

function openSettingsListPop(key){
  const isDesc=key==="descriptions";
  const title=isDesc?t("descs"):t("hds");
  const addLbl=isDesc?t("addDesc"):t("addHd");
  const list=db[key]||[];
  $("hlb").innerHTML=`<h3>✦ ${title}</h3>
  <div style="max-height:280px;overflow:auto;margin-bottom:10px">
    ${list.map((h,i)=>`<div class="row"><span>${esc(h)}</span><span class="acts"><button type="button" class="ib" onclick="listEditForm('${key}',${i})">${t("edit")}</button><button type="button" class="ib del" onclick="delListPop('${key}',${i})">${t("del")}</button></span></div>`).join("")||`<p class="m">${t("noItems")}</p>`}
  </div>
  <button type="button" class="btn" onclick="listEditForm('${key}')">${addLbl}</button>
  <button type="button" class="btn ghost" onclick="closeListPop()">${t("cancel")}</button>`;
  $("hlpop").classList.add("open");
}
function delListPop(key,i){
  if(!confirm(t("confirm")))return;
  db[key].splice(i,1);save();openSettingsListPop(key);render();toast(t("deleted"));
}

function openPrefPop(){
  $("hlb").innerHTML=`<h3>✦ ${t("prefSec")}</h3>
  <label>${t("lang")}</label>
  <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px;margin:6px 0 12px">
    <button type="button" class="hl-opt ${db.lang==='bn'?'active':''}" style="margin:0;justify-content:center" onclick="setPref('lang','bn');openPrefPop()">বাংলা</button>
    <button type="button" class="hl-opt ${db.lang==='en'?'active':''}" style="margin:0;justify-content:center" onclick="setPref('lang','en');openPrefPop()">English</button>
  </div>
  <label>${t("theme")}</label>
  <div style="display:grid;grid-template-columns:1fr 1fr;gap:8px;margin:6px 0 12px">
    ${["dark","amoled","light","sys"].map(k=>`<button type="button" class="hl-opt ${db.theme===k?'active':''}" style="margin:0;justify-content:center" onclick="setPref('theme','${k}');openPrefPop()">${t(k)}</button>`).join("")}
  </div>
  <button type="button" class="btn ghost" onclick="closeListPop()">${t("cancel")}</button>`;
  $("hlpop").classList.add("open");
}

function openPrintScopePop(){
  const opts=[["client",t("cl")],["helper",t("hl")],["both",t("both")],["all",t("all")]];
  $("hlb").innerHTML=`<h3>✦ ${t("scope")}</h3>
  ${opts.map(([val,lbl])=>`<button type="button" class="hl-opt ${pScope===val?'active':''}" onclick="selectPrintScope('${val}')"><span>${esc(lbl)}</span><span>${pScope===val?'✓':'›'}</span></button>`).join("")}
  <button type="button" class="btn ghost" onclick="closeListPop()">${t("cancel")}</button>`;
  $("hlpop").classList.add("open");
}
function selectPrintScope(val){pScope=val;closeListPop();render()}

let pdfPickSearch="";
function openPrintEntityPop(type){
  pdfPickSearch="";
  renderPrintEntityPop(type);
}
function renderPrintEntityPop(type){
  const isCl=type==="client";
  const sq=toEnDigits(pdfPickSearch).toLowerCase();
  const allItems=isCl
    ?db.jobs.map(j=>({id:j.id,lbl:(j.invoiceNo?fmtNum(formatInvDisplay(j.invoiceNo))+" · ":"")+j.clientName,sub:[j.clientPhone?fmtNum(j.clientPhone):"",j.clientAddress,j.desc].filter(Boolean).join(" · "),raw:[j.invoiceNo,formatInvDisplay(j.invoiceNo),j.clientName,j.clientPhone,j.clientAddress,j.desc].join(" ")}))
    :db.helpers.map(h=>({id:h.id,lbl:h.name,sub:[h.phone?fmtNum(h.phone):"",h.address].filter(Boolean).join(" · "),raw:[h.name,h.phone,h.address].join(" ")}));
  const items=sq?allItems.filter(it=>toEnDigits(it.raw).toLowerCase().includes(sq)):allItems;
  const curSel=new Set(isCl?selJobIds:selHelperIds);
  $("hlb").innerHTML=`<h3>✦ ${isCl?t("pickClBtn"):t("pickHlBtn")}</h3>
  <input id="pe_sq" placeholder="${t("search")}" value="${esc(pdfPickSearch)}" oninput="pdfPickSearch=this.value;renderPrintEntityPop('${type}');const el=$('pe_sq');el.focus();el.setSelectionRange(el.value.length,el.value.length)">
  <div style="max-height:250px;overflow:auto;margin-bottom:10px">
    ${items.map(it=>`<label class="chkrow"><input type="checkbox" class="pe_chk" value="${esc(it.id)}" ${curSel.has(it.id)?"checked":""}><div><b>${esc(it.lbl)}</b>${it.sub?`<div class="m">${esc(it.sub)}</div>`:""}</div></label>`).join("")||`<p class="m">${t("noItems")}</p>`}
  </div>
  <button type="button" class="btn" onclick="applyPrintEntityPop('${type}')">${t("apply")}</button>
  <button type="button" class="btn ghost" onclick="closeListPop()">${t("cancel")}</button>`;
  $("hlpop").classList.add("open");
}
function applyPrintEntityPop(type){
  const picked=[...document.querySelectorAll(".pe_chk:checked")].map(x=>x.value);
  if(type==="client")selJobIds=picked;
  else selHelperIds=picked;
  closeListPop();render();
}

function fileToEvidence(f){
  return new Promise(res=>{
    if(!f)return res(null);
    if(f.type.startsWith("image/")){
      const r=new FileReader();
      r.onload=()=>{
        const i=new Image();
        i.onload=()=>{
          const s=Math.min(1,900/Math.max(i.width,i.height));
          const c=document.createElement("canvas");
          c.width=i.width*s;c.height=i.height*s;
          c.getContext("2d").drawImage(i,0,0,c.width,c.height);
          res({type:"image",name:f.name,data:c.toDataURL("image/jpeg",0.72)});
        };
        i.src=r.result;
      };
      r.readAsDataURL(f);
    }else{
      const url=URL.createObjectURL(f);
      res({type:f.type.startsWith("video/")?"video":"file",name:f.name,data:url});
    }
  });
}

function pic(f){return new Promise(res=>{if(!f||!f.type.startsWith("image/"))return res("");const r=new FileReader();r.onload=()=>{const i=new Image();i.onload=()=>{const s=Math.min(1,900/Math.max(i.width,i.height));const c=document.createElement("canvas");c.width=i.width*s;c.height=i.height*s;c.getContext("2d").drawImage(i,0,0,c.width,c.height);res(c.toDataURL("image/jpeg",0.72))};i.src=r.result};r.readAsDataURL(f)})}

function openNativePicker(cb,useCam=false){
  nativeCb=cb;
  const el=useCam?$("native_cam_inp"):$("native_media_inp");
  el.value="";el.click();
}
$("native_media_inp").onchange=async function(){
  const f=this.files[0];this.value="";if(!f||!nativeCb)return;
  if(f.type.startsWith("image/")){const p=await pic(f);if(p)nativeCb(p,f)}
  else{nativeCb("",f)}
};
$("native_cam_inp").onchange=async function(){const f=this.files[0];this.value="";if(!f||!nativeCb)return;const p=await pic(f);if(p)nativeCb(p,f)};

let tempPhotos=[];
function photoPickerHTML(existing=[]){
  tempPhotos=[...(existing||[])];
  return `<div style="margin:6px 0 10px"><button type="button" class="ib" onclick="openNativePicker((img,f)=>{if(img){tempPhotos.push(img);if($('p_prev'))$('p_prev').innerHTML=renderTempPhotos()}else if(f){toast(f.name)}},false)">${t("photo")}</button></div><div id="p_prev" class="th-wrap">${renderTempPhotos()}</div>`;
}
function renderTempPhotos(){
  return tempPhotos.map((src,i)=>`<div style="position:relative;display:inline-block"><img class="th" src="${src}" onclick="showImg('${src}')"><button type="button" onclick="tempPhotos.splice(${i},1);$('p_prev').innerHTML=renderTempPhotos()" style="position:absolute;top:0;right:0;background:var(--r);color:#fff;border:0;border-radius:50%;width:20px;height:20px;font-size:12px">×</button></div>`).join("");
}
function thumbsHTML(item){
  const list=Array.isArray(item.photos)?item.photos:(item.photo?[item.photo]:[]);
  return list.length?`<div class="th-wrap">${list.map(p=>`<img class="th" src="${p}" onclick="event.stopPropagation();showImg('${p}')">`).join("")}</div>`:"";
}

async function ensureMicPermission(){
  if(!navigator.mediaDevices||!navigator.mediaDevices.getUserMedia)return false;
  if(navigator.permissions&&navigator.permissions.query){
    try{const st=await navigator.permissions.query({name:"microphone"});if(st.state==="denied")return false}catch(e){}
  }
  try{const stream=await navigator.mediaDevices.getUserMedia({audio:true});stream.getTracks().forEach(tr=>tr.stop());return true}catch(err){return false}
}
async function startVoiceSearch(targetInputId,onDone){
  const hasMic=await ensureMicPermission();
  if(!hasMic){
    toast(t("micDenied"));
    openAppPermissionSettings();
    return;
  }
  const SR=window.SpeechRecognition||window.webkitSpeechRecognition;
  if(!SR){toast(t("voiceNoSupport"));return}
  try{
    const rec=new SR();rec.lang=db.lang==="bn"?"bn-BD":"en-US";rec.interimResults=false;toast(t("voiceListening"));
    rec.onresult=e=>{const txt=e.results[0][0].transcript||"";if($(targetInputId))$(targetInputId).value=txt;if(onDone)onDone(txt)};
    rec.onerror=e=>{if(e&&e.error==="not-allowed"){toast(t("micDenied"));openAppPermissionSettings()}else toast(t("voiceNoSupport"))};
    rec.start();
  }catch(e){toast(t("micDenied"));openAppPermissionSettings()}
}

async function openDirectQrScanner(){
  $("qrb").innerHTML=`<h3>✦ ${t("qrTitle")}</h3>
  <div class="qr-cam-box" id="qr_cam_wrap"><video id="qr_vid" playsinline muted></video><div class="qr-frame"></div></div>
  <p class="m" id="qr_stat">${t("qrCamActive")}</p>
  <input id="qr_inp" placeholder="INV-1 / ${t("client")}">
  <button type="button" class="btn" onclick="applyQrLookup()">${t("qrOpenBtn")}</button>
  <button type="button" class="btn ghost" onclick="closeQrPop()">${t("cancel")}</button>`;
  $("qrpop").classList.add("open");
  try{
    if(!navigator.mediaDevices||!navigator.mediaDevices.getUserMedia)throw new Error("no_cam");
    qrStream=await navigator.mediaDevices.getUserMedia({video:{facingMode:"environment"}});
    const vid=$("qr_vid");
    if(!vid)return;
    vid.srcObject=qrStream;
    await vid.play();
    qrScanActive=true;
    if("BarcodeDetector" in window){
      const detector=new BarcodeDetector({formats:["qr_code"]});
      const tick=async()=>{
        if(!qrScanActive||!vid)return;
        try{
          const codes=await detector.detect(vid);
          if(codes&&codes.length&&codes[0].rawValue){
            $("qr_inp").value=codes[0].rawValue;
            applyQrLookup();
            return;
          }
        }catch(e){}
        if(qrScanActive)requestAnimationFrame(tick);
      };
      requestAnimationFrame(tick);
    }
  }catch(e){
    closeQrPop();
    toast(t("qrCamErr"));
    openAppPermissionSettings();
  }
}

function applyQrLookup(){
  const raw=toEnDigits(v("qr_inp")).toLowerCase();if(!raw)return;
  const hit=db.jobs.find(j=>[j.id,j.invoiceNo,formatInvDisplay(j.invoiceNo),j.clientName,j.clientPhone,j.clientAddress].some(x=>toEnDigits(String(x||"")).toLowerCase().includes(raw)));
  closeQrPop();
  if(hit){openJob(hit.id)}else{q=v("qr_inp");go("jobs");toast(t("qrNotFound"))}
}

function openGalleryShareSheet(){
  openNativePicker(async(img,f)=>{
    if(!f)return;
    const ev=await fileToEvidence(f);
    if(!ev)return;
    if(!db.jobs.length){
      if(ev.type==="image")showImg(ev.data);
      else toast(f.name);
      return;
    }
    modal(`<h3>✦ ${t("galleryTitle")}</h3>
    <p class="m">${esc(f.name)}</p>
    ${ev.type==="image"?`<img src="${ev.data}" style="max-width:100%;max-height:180px;border-radius:12px;margin-bottom:10px;border:1px solid var(--p)">`:""}
    <label>${t("gallerySaveToJob")}</label>
    ${db.jobs.slice().reverse().map(j=>`<div class="jcard" onclick="attachProofToJob('${j.id}',${JSON.stringify(ev).replace(/"/g,'&quot;')})"><div>${j.invoiceNo?`<span class="inv-badge">${esc(fmtNum(formatInvDisplay(j.invoiceNo)))}</span> `:""}<b>${esc(j.clientName)}</b><div class="m">${esc(j.desc)}</div></div></div>`).join("")}
    <button type="button" class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
  },false);
}

function attachProofToJob(jid,ev){
  const j=find(jid);
  if(!j)return;
  if(ev.type==="image"){
    if(!j.started)j.started={at:nowL(),note:ev.name,photos:[ev.data]};
    else{
      if(!Array.isArray(j.started.photos))j.started.photos=[];
      j.started.photos.push(ev.data);
    }
  }else{
    if(!Array.isArray(j.materialsUsed))j.materialsUsed=[];
    j.materialsUsed.push({id:uid(),date:today(),text:"📎 "+ev.name,photos:[]});
  }
  save();closeModal();openJob(jid);toast(t("saved"));
}

function go(x,push=true){
  view=x;const st={v:x,c:cur,s:sumType};
  if(push&&!(history.state&&history.state.v===x&&history.state.c===cur))history.pushState(st,"");
  render();scrollTo(0,0);
}
function back(){
  if($("imgpop").classList.contains("open")){closeImgPop();return}
  if($("qrpop").classList.contains("open")){closeQrPop();return}
  if($("hlpop").classList.contains("open")){closeListPop();return}
  if($("modal").classList.contains("open")){closeModal();return}
  if($("printpop").classList.contains("open")){closePrintPop();return}
  if(view!=="home"){go("home");return}
  safeHistoryBack();
}
addEventListener("popstate",e=>{
  if(ignoreNextPopState){ignoreNextPopState=false;return}
  if($("imgpop").classList.contains("open")){$("imgpop").classList.remove("open");return}
  if($("qrpop").classList.contains("open")){closeQrPop();return}
  if($("hlpop").classList.contains("open")){$("hlpop").classList.remove("open");return}
  if($("modal").classList.contains("open")){$("modal").classList.remove("open");return}
  if($("printpop").classList.contains("open")){$("printpop").classList.remove("open");return}
  const s=e.state||{v:"home"};
  view=s.v||"home";cur=s.c??cur;sumType=s.s||sumType;
  render();
});
function openSum(ty){sumType=ty;go("sum")}
function openJob(id){cur=id;go("job")}
function goHist(){const n=new Date();cY=n.getFullYear();cM=n.getMonth();cSel=today();cRange="month";go("hist")}

function entries(hid){const o=[];db.jobs.forEach(j=>j.roster.forEach(e=>{const h=e.helpers.find(x=>x.id===hid);if(h)o.push({job:j,entry:e,rate:h.rate})}));return o.sort((a,b)=>a.entry.date.localeCompare(b.entry.date))}
function hPaidOf(hid){return sum(db.helperPayments.filter(p=>p.hid===hid),x=>x.amount)}
function hist(){const o=[];db.jobs.forEach(j=>{
  j.advances.forEach(a=>o.push({d:a.date,id:j.id,c:j.clientName,x:t("adv")+": "+money(a.amount)}));
  (j.materialsOwn||[]).forEach(m=>o.push({d:m.date,id:j.id,c:j.clientName,x:t("matOwn")+": "+money(m.amount)}));
  j.roster.forEach(e=>o.push({d:e.date,id:j.id,c:j.clientName,x:t("roster")+" ("+fmtNum(e.helpers.length)+" "+t("people")+")"}));
  if(j.started)o.push({d:j.started.at.slice(0,10),id:j.id,c:j.clientName,x:t("start")});
  if(j.done)o.push({d:j.done.at.slice(0,10),id:j.id,c:j.clientName,x:t("fin")});
});return o.filter(h=>h.d).sort((a,b)=>b.d.localeCompare(a.d))}
const hRow=h=>`<div class="hist" onclick="openJob('${h.id}')"><span>${esc(h.x)} — <b>${esc(h.c)}</b></span><span class="m">${fd(h.d)}</span></div>`;

function bellData(){
  const tod=today(), now=Date.now();
  const miss=db.jobs.filter(j=>!j.done&&!j.onHold&&j.reminder&&j.reminder.slice(0,10)<tod);
  const al=db.jobs.filter(j=>!j.done&&!j.onHold&&j.reminder&&j.reminder.slice(0,10)>=tod&&new Date(j.reminder).getTime()<=now+864e5);
  return {miss,al};
}
function openAlerts(){
  const b=bellData();
  const row=(j,l,w)=>`<div class="alert ${w?'warn':''}" onclick="closeModal();remPop('${j.id}')"><b>${esc(j.clientName)}</b> — ${esc(j.desc)}<div class="m">${l}</div></div>`;
  const sec=(ti,arr,f,w)=>`<h4>${ti}</h4>`+(arr.map(j=>row(j,f(j),w)).join("")||`<p class="m">${t("noItems")}</p>`);
  modal(`<h3>✦ ${t("alerts")}</h3>`+
    sec(t("miss"),b.miss,j=>`${t("missed")}: ${fd(j.reminder.slice(0,10))} ${fmtNum(j.reminder.slice(11,16))}`,true)+
    sec(t("rem2"),b.al,j=>fdt(j.reminder))+
    `<button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
}
function remPop(id){
  const j=find(id), r=j.reminder||"";
  modal(`<h3>✦ ${t("rem2")}</h3><div class="m">${esc(j.clientName)} — ${esc(j.desc)}</div>
  <p class="m">${r?fdt(r)+" · "+wdName(r.slice(0,10)):"—"}</p>
  <label>${t("date")}</label><input type="date" id="rd" value="${r?r.slice(0,10):today()}">
  <label>${t("tm")}</label><input type="time" id="rt" value="${r?r.slice(11,16):""}">
  <button class="btn" onclick="saveRem('${id}')">${t("apply")}</button>
  <button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
}
function saveRem(id){const j=find(id),d=v("rd"),tm=v("rt");j.reminder=d?d+"T"+(tm||"09:00"):"";save();closeModal();render();toast(t("saved"))}

function render(){
  applyThemeClass();
  const b=bellData();
  const n=new Set([...b.miss,...b.al].map(j=>j.id)).size;
  const activeVer=detectRuntimeVersion();
  $("hdr").innerHTML=`<span class="hdr-t">${t("app")} <span class="hdr-badge">${esc(fmtNum(activeVer))}</span></span>
  <div class="hdr-right">
    <span class="sync-pill" id="syncBadge"></span>
    <button class="bell" onclick="openAlerts()">🔔${n?`<span class="cnt">${fmtNum(n)}</span>`:""}</button>
  </div>`;
  updateHeaderSyncBadge();
  const act=view==="job"?"jobs":(view==="sum"||view==="hist")?"home":(view==="profile"||view==="biz")?"settings":view;
  $("nav").innerHTML=["home","jobs","helpers","pdf","settings"].map(k=>`<button class="${act===k?'active':''}" onclick="go('${k}')">${t(k)}</button>`).join("");
  const P={home,jobs,helpers,pdf:pdfPage,settings,profile:profilePage,biz:bizPage,job:jobPage,sum:sumPage,hist:histPage};
  $("app").innerHTML=P[view]();
}

const jc=(j,tag)=>`<div class="jcard" onclick="openJob('${j.id}')"><div style="flex:1">${j.invoiceNo?`<span class="inv-badge">${esc(fmtNum(formatInvDisplay(j.invoiceNo)))}</span> `:""}<b>${esc(j.clientName)}</b><div class="m">${esc(j.desc||(j.descItems||[]).join(", "))}</div><div class="m">${wdName(j.startDate)}${j.startDate?", ":""}${fd(j.startDate)} ${fmtNum(j.startTime||"")}</div></div><div style="text-align:right">${tag||statusTag(j)||`<b class="red">${money(jD(j))}</b>`}</div></div>`;

function home(){
  const tod=today(), T=sum(db.jobs,jT), P=sum(db.jobs,jP);
  const actCnt=db.jobs.filter(isActiveJob).length;
  const schCnt=db.jobs.filter(isScheduled).length;
  const holdCnt=db.jobs.filter(isOnHold).length;
  const doneCnt=db.jobs.filter(j=>j.done).length;
  const rec=hist().filter(h=>h.d>=addD(tod,-6)).slice(0,10);
  const displayName=db.profile.company||db.profile.name;
  return `<div class="hello">
    <div><h2>${greet()}${displayName?", "+esc(displayName):""}</h2><p>${wdName(tod)}, ${fd(tod)}</p></div>
    <span class="hello-pill">${t("td")}: ${money(T-P)}</span>
  </div>
  <div class="quick">
    <button onclick="jobForm()"><span class="qi">➕</span>${t("nj")}</button>
    <button onclick="helperForm()"><span class="qi">👷</span>${t("nh")}</button>
    <button onclick="pickJob('adv')"><span class="qi">💰</span>${t("adv")}</button>
    <button onclick="pickJob('att')"><span class="qi">📅</span>${t("att")}</button>
  </div>
  <div class="stats">
    <div class="stat" onclick="openSum('con')"><small>${t("tc")} <span>›</span></small><b>${money(T)}</b></div>
    <div class="stat" onclick="openSum('adv')"><small>${t("ta")} <span>›</span></small><b class="green">${money(P)}</b></div>
    <div class="stat" onclick="openSum('due')"><small>${t("td")} <span>›</span></small><b class="red">${money(T-P)}</b></div>
    <div class="stat" onclick="openSum('act')"><small>${t("act")} <span>›</span></small><b class="blue">${fmtNum(actCnt)}</b></div>
    <div class="stat" onclick="openSum('sch')"><small>${t("sched")} <span>›</span></small><b class="purple">${fmtNum(schCnt)}</b></div>
    <div class="stat" onclick="openSum('hold')"><small>${t("hold")} <span>›</span></small><b class="amber">${fmtNum(holdCnt)}</b></div>
    <div class="stat span2" onclick="openSum('done')"><small>${t("done")} <span>${t("viewAll")}</span></small><b class="green">${fmtNum(doneCnt)}</b></div>
  </div>
  <div class="card"><div class="sec">${t("hist")}<a onclick="goHist()">${t("allHist")} ›</a></div>${rec.map(hRow).join("")||`<p class="m">${t("noItems")}</p>`}</div>`;
}

function sumPage(){
  const title={due:t("td"),adv:t("ta"),con:t("tc"),act:t("act"),sch:t("sched"),hold:t("hold"),done:t("done")}[sumType];
  let it=[];
  if(sumType==="due")it=db.jobs.filter(j=>jD(j)>0).map(j=>({id:j.id,n:(j.invoiceNo?fmtNum(formatInvDisplay(j.invoiceNo))+" · ":"")+j.clientName,s:j.desc,a:jD(j),c:"red"})).sort((a,b)=>b.a-a.a);
  if(sumType==="adv")it=db.jobs.flatMap(j=>j.advances.map(a=>({id:j.id,n:(j.invoiceNo?fmtNum(formatInvDisplay(j.invoiceNo))+" · ":"")+j.clientName,s:fd(a.date)+(a.method?" · "+a.method:""),a:a.amount,c:"green",d:a.date}))).sort((a,b)=>b.d.localeCompare(a.d));
  if(sumType==="con")it=db.jobs.map(j=>({id:j.id,n:(j.invoiceNo?fmtNum(formatInvDisplay(j.invoiceNo))+" · ":"")+j.clientName,s:j.desc,a:jT(j),c:""})).sort((a,b)=>b.a-a.a);
  if(sumType==="act")it=db.jobs.filter(isActiveJob).map(j=>({id:j.id,n:(j.invoiceNo?fmtNum(formatInvDisplay(j.invoiceNo))+" · ":"")+j.clientName,s:j.desc+" · "+fd(j.startDate)+" "+fmtNum(j.startTime||""),a:jD(j),c:"red"}));
  if(sumType==="sch")it=db.jobs.filter(isScheduled).sort((a,b)=>(a.startDate+(a.startTime||"")).localeCompare(b.startDate+(b.startTime||""))).map(j=>({id:j.id,n:(j.invoiceNo?fmtNum(formatInvDisplay(j.invoiceNo))+" · ":"")+j.clientName,s:j.desc+" · "+wdName(j.startDate)+", "+fd(j.startDate)+" "+fmtNum(j.startTime||""),a:jT(j),c:"purple"}));
  if(sumType==="hold")it=db.jobs.filter(isOnHold).map(j=>({id:j.id,n:(j.invoiceNo?fmtNum(formatInvDisplay(j.invoiceNo))+" · ":"")+j.clientName,s:(j.holdNote?j.holdNote+" · ":"")+j.desc,a:jD(j),c:"amber"}));
  if(sumType==="done")it=db.jobs.filter(j=>j.done).sort((a,b)=>b.done.at.localeCompare(a.done.at)).map(j=>({id:j.id,n:(j.invoiceNo?fmtNum(formatInvDisplay(j.invoiceNo))+" · ":"")+j.clientName,s:j.desc+" · "+fd(j.done.at.slice(0,10)),a:jT(j),c:"green"}));
  const isCount=["act","sch","hold","done"].includes(sumType);
  const shown=isCount?fmtNum(it.length):money(sum(it,x=>x.a));
  return `<button class="btn ghost" onclick="back()">${t("back")}</button>
  <div class="card"><div class="m">${title}</div><div class="big">${shown}</div></div>
  <div class="card">${it.map(x=>`<div class="jcard" onclick="openJob('${x.id}')">
    <div style="flex:1"><b>${esc(x.n)}</b><div class="m">${esc(x.s)}</div></div>
    <div style="text-align:right">
      ${!isCount?`<b class="${x.c}">${money(x.a)}</b>`:""}
      <div class="acts" style="justify-content:flex-end" onclick="event.stopPropagation()">
        <button class="ib" onclick="jobForm('${x.id}')">${t("edit")}</button>
        <button class="ib del" onclick="delJob('${x.id}',true)">${t("del")}</button>
      </div>
    </div>
  </div>`).join("")||`<p class="m">${t("noItems")}</p>`}</div>`;
}

function histPage(){
  if(cY===null){goHist();return ""}
  const all=hist(), marks=new Set(all.map(h=>h.d));
  const first=new Date(cY,cM,1).getDay(), days=new Date(cY,cM+1,0).getDate();
  let cells="";
  for(let i=0;i<first;i++)cells+="<span></span>";
  for(let d=1;d<=days;d++){const s=cY+"-"+pad(cM+1)+"-"+pad(d);cells+=`<button class="day ${cSel===s?'sel':''}" onclick="cSel='${s}';render()">${fmtNum(d)}${marks.has(s)?'<i class="dot"></i>':''}</button>`}
  let shown;
  if(cRange==="day")shown=all.filter(h=>h.d===cSel);
  else if(cRange==="3"){const set=[0,1,2].map(i=>addD(cSel,-i));shown=all.filter(h=>set.includes(h.d))}
  else shown=all.filter(h=>h.d.slice(0,7)===cY+"-"+pad(cM+1));
  const mn=fmtNum(new Date(cY,cM,1).toLocaleDateString(loc(),{month:"long",year:"numeric"}));
  const rb=(r,l)=>`<button class="ib ${cRange===r?'sel':''}" onclick="cRange='${r}';render()">${l}</button>`;
  return `<button class="btn ghost" onclick="back()">${t("back")}</button>
  <div class="card"><div class="cal-h"><button class="ib" onclick="shiftM(-1)">${t("prev")}</button><b>${mn}</b><button class="ib" onclick="shiftM(1)">${t("next")}</button></div>
  <div class="cal">${t("wds").map(w=>`<div class="wk">${w}</div>`).join("")}${cells}</div>
  <button class="ib" onclick="goHist()">${t("goT")}</button></div>
  <div class="card"><div class="sec">${fd(cSel)}</div><div class="chip-bar">${rb("day",t("day"))}${rb("3",t("m3"))}${rb("month",t("m1"))}</div>${shown.map(hRow).join("")||`<p class="m">${t("noDay")}</p>`}</div>`;
}
function shiftM(k){cM+=k;if(cM<0){cM=11;cY--}if(cM>11){cM=0;cY++}render()}

function jobs(){
  let f=db.jobs.filter(j=>[j.invoiceNo,formatInvDisplay(j.invoiceNo),j.clientName,j.clientPhone,j.clientAddress,j.desc,j.customDesc,...(j.descItems||[])].some(x=>toEnDigits(String(x||"")).toLowerCase().includes(toEnDigits(q).toLowerCase())));
  if(jFilter==="act")f=f.filter(isActiveJob);
  if(jFilter==="sch")f=f.filter(isScheduled);
  if(jFilter==="hold")f=f.filter(isOnHold);
  if(jFilter==="due")f=f.filter(j=>jD(j)>0);
  if(jFilter==="done")f=f.filter(j=>j.done);
  f=f.slice().reverse();
  const fb=(k,l)=>`<button class="ib ${jFilter===k?'sel':''}" onclick="jFilter='${k}';render()">${l}</button>`;
  return `<button class="btn" onclick="jobForm()">${t("newJob")}</button>
  <div class="search-bar">
    <input id="sq" placeholder="${t("search")}" value="${esc(q)}" oninput="q=this.value;keepQ()">
    <button type="button" class="s-tool" title="${t("voiceSearch")}" onclick="startVoiceSearch('sq',val=>{q=val;keepQ()})">🎤</button>
    <button type="button" class="s-tool" title="${t("qrScan")}" onclick="openDirectQrScanner()">📷</button>
    <button type="button" class="s-tool" title="${t("galleryPick")}" onclick="openGalleryShareSheet()">🖼️</button>
  </div>
  <div class="chips">${fb("all",t("all"))}${fb("act",t("fAct"))}${fb("sch",t("fSch"))}${fb("hold",t("fHold"))}${fb("due",t("fDue"))}${fb("done",t("fDone"))}</div>
  ${f.map(j=>`<div class="card">${jc(j)}</div>`).join("")||`<p class="m">${t("noItems")}</p>`}`;
}
function keepQ(){const p=$("sq").selectionStart;render();$("sq").focus();$("sq").setSelectionRange(p,p)}

const crow=c=>`<div class="crow" data-id="${c&&c.id||""}"><input class="ct" value="${esc(c&&c.text||"")}" placeholder="${t("head")}" onfocus="headFocus(this)" onclick="headFocus(this)"><input class="ca" type="text" inputmode="decimal" pattern="[0-9.]*" oninput="localizeInputDigits(this)" value="${c&&c.amount!==undefined&&c.amount!==""?fmtNum(c.amount):""}" placeholder="${t("amt")}"><button class="ib del" onclick="this.parentElement.remove()">×</button></div>`;

function jobForm(id){
  const j=id?find(id):{invoiceNo:nextInv(),contract:[],descItems:[],customDesc:"",helperCount:1,startDate:today(),clientPhone:""};
  draftDescItems=[...(j.descItems||[])];
  const initCustom=j.customDesc||"";
  const hcVal=j.helperCount??1;
  const invShown=formatInvDisplay(j.invoiceNo||nextInv());
  modal(`<h3>✦ ${id?t("edit"):t("newJob")}</h3>
  <label>${t("invNo")}</label><input id="jinv" value="${esc(fmtNum(invShown))}">
  <label>${t("client")}</label><input id="jn" value="${esc(j.clientName||"")}">
  <label>${t("addr")}</label><input id="ja" value="${esc(j.clientAddress||"")}">
  <label>${t("phone")}</label><input id="jp" type="tel" value="${esc(fmtNum(j.clientPhone||""))}">
  <label>${t("desc")}</label>
  <div class="pick-trigger" onclick="openDescPickerPop()"><span id="desc_pick_lbl">${draftDescItems.length?esc(draftDescItems.join(" • ")):t("pickDescBtn")}</span><span>▾</span></div>
  <label>${t("customDescLbl")}</label>
  <textarea id="jd_custom" placeholder="${t("customDescPh")}">${esc(initCustom)}</textarea>
  <label>${t("sd")}</label><input type="date" id="js" value="${j.startDate||""}">
  <label>${t("tm")}</label><input type="time" id="jt" value="${j.startTime||""}">
  <label>${t("rem")}</label><input type="datetime-local" id="jr" value="${j.reminder||""}">
  <label>${t("hc")}</label>
  <input type="hidden" id="jh" value="${hcVal}">
  <div class="pick-trigger" onclick="openHelperCountPop()"><span id="jh_lbl">${fmtNum(hcVal)} ${t("people")}</span><span>▾</span></div>
  <label class="chkrow"><input type="checkbox" id="jurg" ${j.urgent?"checked":""}> ${t("urgent")}</label>
  <br><label>${t("contract")}</label><div id="jc">${j.contract.map(crow).join("")}</div>
  <button type="button" class="ib" onclick="$('jc').insertAdjacentHTML('beforeend',crow())">${t("addBtn")}</button>
  <br><br><button class="btn" onclick="saveJob('${id||""}')">${t("save")}</button>
  <button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
}
function saveJob(id){
  const cs=[...document.querySelectorAll("#jc .crow")].map(r=>({id:r.dataset.id||uid(),text:r.querySelector(".ct").value.trim(),amount:Number(toEnDigits(r.querySelector(".ca").value))||0})).filter(c=>c.text||c.amount);
  cs.forEach(c=>{if(c.text&&!db.headlines.includes(c.text))db.headlines.push(c.text)});
  const picked=[...draftDescItems];
  const customRaw=v("jd_custom");
  const customParts=customRaw.split(/\n/).map(s=>s.trim()).filter(Boolean);
  const combinedList=[...picked,...customParts.filter(x=>!picked.includes(x))];
  const combinedDesc=combinedList.join(" • ");
  const rawInv=toEnDigits(v("jinv"))||nextInv();
  const d={invoiceNo:formatInvDisplay(rawInv),clientName:v("jn"),clientAddress:v("ja"),clientPhone:toEnDigits(v("jp")),desc:combinedDesc,descItems:picked,customDesc:customRaw,startDate:v("js"),startTime:v("jt"),reminder:v("jr"),helperCount:Number(toEnDigits(v("jh")))||0,urgent:$("jurg").checked,contract:cs};
  if(!d.clientName){toast(t("needC"));return}
  if(id)Object.assign(find(id),d);
  else db.jobs.push({id:uid(),extras:[],advances:[],roster:[],materialsUsed:[],materialsOwn:[],...d});
  save();closeModal();render();toast(t("saved"));
}
function delJob(id,stay=false){if(!confirm(t("confirm")))return;db.jobs=db.jobs.filter(j=>j.id!==id);save();if(stay)render();else go("jobs");toast(t("deleted"))}
function delIn(jid,list,iid){if(!confirm(t("confirm")))return;const j=find(jid);j[list]=j[list].filter(x=>x.id!==iid);save();render();toast(t("deleted"))}

function holdForm(jid){
  const j=find(jid);
  modal(`<h3>✦ ${t("hold")}</h3><label>${t("holdReason")}</label><textarea id="hrn">${esc(j.holdNote||"")}</textarea>
  <button class="btn warnbtn" onclick="setHold('${jid}',true)">${t("holdBtn")}</button>
  <button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
}
function setHold(jid,state){
  const j=find(jid);
  if(state){j.onHold=true;j.holdNote=v("hrn");j.holdAt=today();closeModal()}
  else{j.onHold=false;delete j.holdNote;delete j.holdAt}
  save();render();toast(t("saved"));
}
function cleanTel(p){return toEnDigits(String(p||"")).replace(/[^\d+]/g,"")}

function jobPage(){
  const j=find(cur);
  if(!j){view="jobs";return jobs()}
  const mk=k=>j[k]?`<div class="row"><div><div>${fdt(j[k].at)}</div><div class="m">${esc(j[k].note)}</div>${thumbsHTML(j[k])}</div><span class="acts"><button class="ib" onclick="markForm('${j.id}','${k}')">${t("edit")}</button><button class="ib del" onclick="delMark('${j.id}','${k}')">${t("del")}</button></span></div>`:"";
  const ro=[...j.roster].sort((a,b)=>(a.date+a.time).localeCompare(b.date+b.time)).map(e=>`<div class="row"><div><b>${wdName(e.date)}, ${fd(e.date)}</b> ${fmtNum(e.time||"")}<div class="m">${e.helpers.map(h=>esc(hOf(h.id).name)+" ("+money(h.rate)+")").join(", ")}</div><div class="m">${fmtNum(e.helpers.length)} ${t("people")} · ${t("pay")}: ${money(rP(e))}</div>${thumbsHTML(e)}</div><span class="acts"><button class="ib" onclick="rosterForm('${j.id}','${e.id}')">${t("edit")}</button><button class="ib del" onclick="delIn('${j.id}','roster','${e.id}')">${t("del")}</button></span></div>`).join("");
  const li=list=>j[list].map(x=>`<div class="row"><div><b>${esc(x.text||"")}</b> <span class="m">${x.date?fd(x.date):""}${x.method?" · "+esc(x.method):""}</span>${x.note?`<div class="m">${esc(x.note)}</div>`:""}${thumbsHTML(x)}</div><div style="text-align:right"><b>${money(x.amount)}</b><div class="acts"><button class="ib" onclick="itemForm('${j.id}','${list}','${x.id}')">${t("edit")}</button><button class="ib del" onclick="delIn('${j.id}','${list}','${x.id}')">${t("del")}</button></div></div></div>`).join("");
  const matRows=(list,withPrice)=>(j[list]||[]).map(x=>`<div class="row"><div><b>${fd(x.date)}</b><div style="white-space:pre-line">${esc(x.text)}</div>${thumbsHTML(x)}</div><div style="text-align:right">${withPrice?`<b class="amber">${money(x.amount)}</b>`:""}<div class="acts"><button class="ib" onclick="matForm('${j.id}','${list}','${x.id}')">${t("edit")}</button><button class="ib del" onclick="delIn('${j.id}','${list}','${x.id}')">${t("del")}</button></div></div></div>`).join("");

  const framedItems=[];
  (j.descItems||[]).forEach(item=>{if(item&&!framedItems.includes(item))framedItems.push(item)});
  if(j.customDesc)j.customDesc.split(/\n/).map(s=>s.trim()).filter(Boolean).forEach(item=>{if(!framedItems.includes(item))framedItems.push(item)});
  if(!framedItems.length&&j.desc)j.desc.split(/\n|•/).map(s=>s.trim()).filter(Boolean).forEach(item=>{if(!framedItems.includes(item))framedItems.push(item)});
  const telHref=cleanTel(j.clientPhone);

  return `<button class="btn ghost" onclick="back()">${t("back")}</button>
  <div class="card">
    <div class="sec"><div>${j.invoiceNo?`<span class="inv-badge">${esc(fmtNum(formatInvDisplay(j.invoiceNo)))}</span> `:""}<h3 style="display:inline">${esc(j.clientName)}</h3></div>${statusTag(j)}</div>
    <p>${esc(j.clientAddress)} ${j.clientAddress?`<button class="ib" onclick="copyTxt('${esc(j.clientAddress)}')">${t("copyAddr")}</button>`:""}</p>
    ${j.clientPhone?`<p><a class="phone-link" href="tel:${esc(telHref)}" onclick="dialPhoneNumber('${esc(telHref)}',event)">📞 ${esc(fmtNum(j.clientPhone))}</a></p>`:""}
    ${framedItems.length?`<div class="desc-frames">${framedItems.map(item=>`<div class="desc-frame">✦ ${esc(item)}</div>`).join("")}</div>`:""}
    <div class="sched-box">
      <div class="sched-item"><b>${t("sd")}:</b> ${wdName(j.startDate)}, ${fd(j.startDate)} ${fmtNum(j.startTime||"")}</div>
      <div class="sched-item"><b>${t("hc2")}:</b> ${fmtNum(j.helperCount)} ${t("people")}</div>
    </div>
    ${j.reminder?`<p class="m">${t("rem2")}: ${fdt(j.reminder)} <button class="ib" onclick="remPop('${j.id}')">${t("resch")}</button></p>`:""}
    ${isOnHold(j)?`<div class="box-note">⏸️ <b>${t("hold")}:</b> ${esc(j.holdNote||"-")}</div>`:""}
    <div class="row"><span>${t("contract")} + ${t("extra")}</span><b>${money(sum(j.contract,x=>x.amount)+sum(j.extras,x=>x.amount))}</b></div>
    ${jMatOwn(j)?`<div class="row"><span>${t("matCollect")}</span><b class="amber">${money(jMatOwn(j))}</b></div>`:""}
    <div class="row"><b>${t("tot")}</b><b>${money(jT(j))}</b></div>
    <div class="row"><b>${t("paid")}</b><b class="green">${money(jP(j))}</b></div>
    <div class="row"><b>${t("due")}</b><b class="red">${money(jD(j))}</b></div>
    <div class="acts" style="margin-top:10px">
      <button class="btn ghost" onclick="jobForm('${j.id}')">${t("edit")}</button>
      ${!j.done?(isOnHold(j)?`<button class="btn" onclick="setHold('${j.id}',false)">▶ ${t("resumeBtn")}</button>`:`<button class="btn warnbtn" onclick="holdForm('${j.id}')">⏸ ${t("holdBtn")}</button>`):""}
      <button class="btn danger" onclick="delJob('${j.id}')">${t("del")}</button>
    </div>
  </div>
  <div class="card"><h4>${t("contract")}</h4>${li("contract")}${li("extras")}
  <div class="acts"><button class="ib" onclick="itemForm('${j.id}','contract')">${t("addBtn")}</button><button class="ib" onclick="itemForm('${j.id}','extras')">${t("addBtn")} (${t("extra")})</button></div></div>
  <div class="card"><h4>${t("matUsed")}</h4>${matRows("materialsUsed",false)||`<p class="m">${t("noItems")}</p>`}<button class="btn ghost" onclick="matForm('${j.id}','materialsUsed')">${t("addBtn")}</button></div>
  <div class="card"><h4>${t("matOwn")}</h4>${matRows("materialsOwn",true)||`<p class="m">${t("noItems")}</p>`}<button class="btn" onclick="matForm('${j.id}','materialsOwn')">${t("addBtn")}</button></div>
  <div class="card"><h4>${t("adv")}</h4>${li("advances")}<button class="btn" onclick="itemForm('${j.id}','advances')">${t("addBtn")}</button></div>
  <div class="card"><h4>${t("start")}</h4>${mk("started")}<button class="btn" onclick="markForm('${j.id}','started')">${t("addBtn")}</button></div>
  <div class="card"><h4>${t("fin")}</h4>${mk("done")}<button class="btn" onclick="markForm('${j.id}','done')">${t("addBtn")}</button></div>
  <div class="card"><h4>${t("roster")}</h4>${ro||`<p class="m">${t("noItems")}</p>`}<button class="btn" onclick="rosterForm('${j.id}')">${t("addBtn")}</button></div>`;
}

function matForm(jid,list,mid){
  const j=find(jid), it=(mid&&(j[list]||[]).find(x=>x.id===mid))||{date:today(),photos:[]};
  const withPrice=list==="materialsOwn";
  const exPhotos=Array.isArray(it.photos)?it.photos:(it.photo?[it.photo]:[]);
  modal(`<h3>✦ ${withPrice?t("matOwn"):t("matUsed")}</h3>
  <label>${t("date")}</label><input type="date" id="mdt" value="${it.date||today()}">
  <label>${t("matList")}</label><textarea id="mtx" rows="4">${esc(it.text||"")}</textarea>
  ${withPrice?`<label>${t("matPrice")}</label><input type="text" inputmode="decimal" pattern="[0-9.]*" oninput="localizeInputDigits(this)" id="mam" value="${it.amount!==undefined&&it.amount!==""?fmtNum(it.amount):""}">`:""}
  ${photoPickerHTML(exPhotos)}
  <br><button class="btn" onclick="saveMat('${jid}','${list}','${mid||""}')">${t("save")}</button>
  <button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
}
function saveMat(jid,list,mid){
  const j=find(jid), text=v("mtx");
  if(!text){toast(t("needMat"));return}
  const d={date:v("mdt"),text,photos:[...tempPhotos]};
  if(list==="materialsOwn")d.amount=numVal("mam");
  if(!Array.isArray(j[list]))j[list]=[];
  if(mid)Object.assign(j[list].find(x=>x.id===mid),d);
  else j[list].push({id:uid(),...d});
  save();closeModal();render();toast(t("saved"));
}

function itemForm(jid,list,iid){
  const j=find(jid), it=(iid&&j[list].find(x=>x.id===iid))||{date:today(),method:db.payMethods[0]||t("pmCash")};
  let f="";
  if(list==="contract")f=`<label>${t("head")}</label><input id="i1" value="${esc(it.text||"")}" onfocus="headFocus(this)" onclick="headFocus(this)"><label>${t("amt")}</label><input id="i2" type="text" inputmode="decimal" pattern="[0-9.]*" oninput="localizeInputDigits(this)" value="${it.amount!==undefined&&it.amount!==""?fmtNum(it.amount):""}">`;
  if(list==="extras")f=`<label>${t("desc")}</label><input id="i1" value="${esc(it.text||"")}"><label>${t("amt")}</label><input id="i2" type="text" inputmode="decimal" pattern="[0-9.]*" oninput="localizeInputDigits(this)" value="${it.amount!==undefined&&it.amount!==""?fmtNum(it.amount):""}">`;
  if(list==="advances"){
    draftPayMethod=it.method||db.payMethods[0]||t("pmCash");
    f=`<label>${t("amt")}</label><input id="i2" type="text" inputmode="decimal" pattern="[0-9.]*" oninput="localizeInputDigits(this)" value="${it.amount!==undefined&&it.amount!==""?fmtNum(it.amount):""}">
    <label>${t("payMethod")}</label><input type="hidden" id="im" value="${esc(draftPayMethod)}">
    <div class="pick-trigger" onclick="openPayMethodPop()"><span id="im_lbl">${esc(draftPayMethod)}</span><span>▾</span></div>
    <label>${t("note")}</label><input id="in" value="${esc(it.note||"")}">`;
  }
  const dt=list==="contract"?"":`<label>${t("date")}</label><input type="date" id="idt" value="${it.date||today()}">`;
  const exPhotos=Array.isArray(it.photos)?it.photos:(it.photo?[it.photo]:[]);
  const pp=list==="advances"?photoPickerHTML(exPhotos):"";
  modal(`<h3>✦ ${iid?t("edit"):t("addBtn")}</h3>${f}${dt}${pp}
  <br><button class="btn" onclick="saveItem('${jid}','${list}','${iid||""}')">${t("save")}</button>
  <button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
}
function saveItem(jid,list,iid){
  const j=find(jid), d={};
  if(list==="contract"){d.text=v("i1");d.amount=numVal("i2");if(!d.text){toast(t("needH"));return}if(!db.headlines.includes(d.text))db.headlines.push(d.text)}
  if(list==="extras"){d.text=v("i1");d.amount=numVal("i2");d.date=v("idt")}
  if(list==="advances"){d.amount=numVal("i2");d.date=v("idt");d.method=v("im");d.note=v("in");d.photos=[...tempPhotos]}
  if(iid)Object.assign(j[list].find(x=>x.id===iid),d);
  else j[list].push({id:uid(),...d});
  save();closeModal();render();toast(t("saved"));
}

function markForm(jid,k){
  const m=find(jid)[k]||{};
  const exPhotos=Array.isArray(m.photos)?m.photos:(m.photo?[m.photo]:[]);
  modal(`<h3>✦ ${t("addBtn")}</h3><label>${t("tm")}</label><input type="datetime-local" id="mt" value="${m.at||nowL()}">
  <label>${t("note")}</label><textarea id="mn">${esc(m.note||"")}</textarea>${photoPickerHTML(exPhotos)}
  <br><button class="btn" onclick="saveMark('${jid}','${k}')">${t("save")}</button>
  <button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
}
function saveMark(jid,k){
  const j=find(jid);j[k]={at:v("mt"),note:v("mn"),photos:[...tempPhotos]};
  if(k==="done")j.onHold=false;
  save();closeModal();render();toast(t("saved"));
}
function delMark(jid,k){if(!confirm(t("confirm")))return;delete find(jid)[k];save();render()}

function rosterForm(jid,rid){
  if(!db.helpers.length){toast(t("noH"));return}
  const j=find(jid), r=rid?j.roster.find(x=>x.id===rid):null;
  const pk=Object.fromEntries((r?r.helpers:[]).map(h=>[h.id,h.rate]));
  const exPhotos=r?(Array.isArray(r.photos)?r.photos:(r.photo?[r.photo]:[])):[];
  modal(`<h3>✦ ${t("addBtn")}</h3><label>${t("date")}</label><input type="date" id="rdt" value="${r?r.date:today()}">
  <label>${t("tm")}</label><input type="time" id="rtm" value="${r?r.time:""}">${photoPickerHTML(exPhotos)}
  <label>${t("sel")}</label>
  ${db.helpers.map(h=>`<div class="hrow"><input type="checkbox" class="hc" data-id="${h.id}" ${h.id in pk?"checked":""} onchange="rc()"><span>${esc(h.name)}</span><input type="text" inputmode="decimal" pattern="[0-9.]*" oninput="localizeInputDigits(this);rc()" class="hr" value="${fmtNum(h.id in pk?pk[h.id]:(h.rate||0))}"></div>`).join("")}
  <div class="row"><span>${t("hc2")}</span><b id="rcn">${fmtNum(0)}</b></div>
  <div class="row"><span>${t("pay")}</span><b class="green" id="rpy">${fmtNum(0)}</b></div>
  <br><button class="btn" onclick="saveRoster('${jid}','${rid||""}')">${t("save")}</button>
  <button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
  rc();
}
function rc(){const c=[...document.querySelectorAll(".hc")].filter(x=>x.checked);$("rcn").textContent=fmtNum(c.length);$("rpy").textContent=money(sum(c,x=>toEnDigits(x.closest(".hrow").querySelector(".hr").value)))}
function saveRoster(jid,rid){
  const j=find(jid);
  const hs=[...document.querySelectorAll(".hc")].filter(c=>c.checked).map(c=>({id:c.dataset.id,rate:Number(toEnDigits(c.closest(".hrow").querySelector(".hr").value))||0}));
  if(!hs.length){toast(t("needHelp"));return}
  const old=rid?j.roster.find(x=>x.id===rid):null;
  const d={date:v("rdt"),time:v("rtm"),helpers:hs,photos:[...tempPhotos]};
  if(old)Object.assign(old,d);else j.roster.push({id:uid(),...d});
  save();closeModal();render();toast(t("saved"));
}

function helpers(){
  const f=db.helpers.filter(h=>[h.name,h.phone,h.address].some(x=>toEnDigits(String(x||"")).toLowerCase().includes(toEnDigits(hq).toLowerCase())));
  return `<button class="btn" onclick="helperForm()">${t("newH")}</button>
  <div class="search-bar"><input id="hs" placeholder="${t("search")}" value="${esc(hq)}" oninput="hq=this.value;keepH()"><button type="button" class="s-tool" title="${t("voiceSearch")}" onclick="startVoiceSearch('hs',val=>{hq=val;keepH()})">🎤</button></div>
  ${f.map(h=>{
    const e=entries(h.id), tot=sum(e,x=>x.rate), pd=hPaidOf(h.id), due=tot-pd;
    const pays=db.helperPayments.filter(p=>p.hid===h.id).sort((a,b)=>b.date.localeCompare(a.date));
    const hTel=cleanTel(h.phone);
    return `<div class="card">
      <div class="row">
        <div><b>${esc(h.name)}</b><div class="m">${esc(h.address)}</div>${h.phone?`<div style="margin:4px 0"><a class="phone-link" style="padding:3px 9px;font-size:12.5px" href="tel:${esc(hTel)}" onclick="dialPhoneNumber('${esc(hTel)}',event)">📞 ${esc(fmtNum(h.phone))}</a></div>`:""}<div class="m">${t("dRate")}: ${money(h.rate)} · ${t("daysL")}: ${fmtNum(e.length)}</div></div>
        <div style="text-align:right"><div>${t("pay")}: <b>${money(tot)}</b></div><div class="green">${t("hPaid")}: ${money(pd)}</div><div class="red"><b>${t("hDue")}: ${money(due)}</b></div></div>
      </div>
      ${pays.length?`<div style="margin-top:6px"><small class="m">${t("hPayHist")}:</small>${pays.map(p=>`<div class="row" style="padding:4px 0;font-size:13px"><span>${fd(p.date)} ${p.note?"· "+esc(p.note):""}</span><span><b class="green">${money(p.amount)}</b> <button class="ib del" onclick="delHPay('${p.id}')">×</button></span></div>`).join("")}</div>`:""}
      <div class="acts"><button class="btn" onclick="hPayForm('${h.id}')">${t("hPayAdd")}</button><button class="ib" onclick="helperForm('${h.id}')">${t("edit")}</button><button class="ib del" onclick="delHelper('${h.id}')">${t("del")}</button></div>
    </div>`}).join("")||`<p class="m">${t("noItems")}</p>`}`;
}
function keepH(){const p=$("hs").selectionStart;render();$("hs").focus();$("hs").setSelectionRange(p,p)}
function hPayForm(hid){
  modal(`<h3>✦ ${t("hPayAdd")} — ${esc(hOf(hid).name)}</h3><label>${t("date")}</label><input type="date" id="hpd" value="${today()}">
  <label>${t("amt")}</label><input type="text" inputmode="decimal" pattern="[0-9.]*" oninput="localizeInputDigits(this)" id="hpa"><label>${t("note")}</label><input id="hpn">
  <button class="btn" onclick="saveHPay('${hid}')">${t("save")}</button><button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
}
function saveHPay(hid){const amt=numVal("hpa");if(!amt)return;db.helperPayments.push({id:uid(),hid,date:v("hpd"),amount:amt,note:v("hpn")});save();closeModal();render();toast(t("saved"))}
function delHPay(pid){if(!confirm(t("confirm")))return;db.helperPayments=db.helperPayments.filter(p=>p.id!==pid);save();render();toast(t("deleted"))}

function helperForm(id){
  const h=id?hOf(id):{name:"",address:"",phone:"",rate:0};
  modal(`<h3>✦ ${id?t("edit"):t("newH")}</h3><label>${t("name")}</label><input id="hn" value="${esc(h.name)}">
  <label>${t("addr")}</label><input id="ha" value="${esc(h.address)}"><label>${t("phone")}</label><input id="hp" type="tel" value="${esc(fmtNum(h.phone||""))}">
  <label>${t("dRate")}</label><input id="hr" type="text" inputmode="decimal" pattern="[0-9.]*" oninput="localizeInputDigits(this)" value="${fmtNum(h.rate||0)}">
  <button class="btn" onclick="saveHelper('${id||""}')">${t("save")}</button><button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
}
function saveHelper(id){const d={name:v("hn"),address:v("ha"),phone:toEnDigits(v("hp")),rate:numVal("hr")};if(!d.name){toast(t("needN"));return}if(id)Object.assign(db.helpers.find(x=>x.id===id),d);else db.helpers.push({id:uid(),...d});save();closeModal();render();toast(t("saved"))}
function delHelper(id){if(!confirm(t("confirm")))return;db.helpers=db.helpers.filter(h=>h.id!==id);save();render()}

function qrMatrix(text){
  const n=21, g=Array.from({length:n},()=>Array(n).fill(false));
  const finder=(r0,c0)=>{for(let r=0;r<7;r++)for(let c=0;c<7;c++){const edge=r===0||r===6||c===0||c===6;const inner=r>=2&&r<=4&&c>=2&&c<=4;g[r0+r][c0+c]=edge||inner}};
  finder(0,0);finder(0,n-7);finder(n-7,0);
  for(let i=8;i<n-8;i++){g[6][i]=i%2===0;g[i][6]=i%2===0}
  let h=2166136261;
  for(let i=0;i<text.length;i++){h^=text.charCodeAt(i);h=Math.imul(h,16777619)}
  for(let r=0;r<n;r++)for(let c=0;c<n;c++){
    if(g[r][c]||(r<8&&c<8)||(r<8&&c>=n-8)||(r>=n-8&&c<8))continue;
    h^=(r*31+c*17+text.length);h=Math.imul(h,16777619);
    g[r][c]=((h>>>((r+c)%16))&1)===1;
  }
  return g;
}
function qrSvg(payload,size=88){
  const m=qrMatrix(payload||"Aajker Kaj"), n=m.length, cell=(size/n).toFixed(2);
  let rects=`<rect width="${size}" height="${size}" fill="#ffffff"/>`;
  for(let r=0;r<n;r++)for(let c=0;c<n;c++)if(m[r][c])rects+=`<rect x="${(c*size/n).toFixed(2)}" y="${(r*size/n).toFixed(2)}" width="${cell}" height="${cell}" fill="#0f172a"/>`;
  return `<svg width="${size}" height="${size}" viewBox="0 0 ${size} ${size}" xmlns="http://www.w3.org/2000/svg">${rects}</svg>`;
}

function pdfPage(){
  const cF=[["cinv",t("invNo")],["cn",t("client")],["ca",t("addr")],["cp",t("phone")],["cd",t("desc")],["cc",t("contract")],["cmat",t("matUsed")],["cmatown",t("matOwn")],["cadv",t("adv")],["cdue",t("due")],["cro",t("roster")]];
  const hF=[["hn",t("name")],["ha",t("addr")],["hp",t("phone")],["hd",t("date")],["hpay",t("pay")]];
  const fields=(pScope==="client"?cF:pScope==="helper"?hF:cF.concat(hF));
  const scopeLbl={client:t("cl"),helper:t("hl"),both:t("both"),all:t("all")}[pScope]||t("cl");

  let pickUI="";
  if(pScope==="client"){
    const lbl=selJobIds.length?selJobIds.map(id=>find(id)?.clientName).filter(Boolean).join(", "):t("all");
    pickUI=`<div class="prem-pick" onclick="openPrintEntityPop('client')"><div><div class="m" style="font-weight:700;color:var(--p)">✦ ${t("cl")}</div><b style="font-size:15.5px">${esc(lbl)}</b></div><span style="color:var(--p);font-size:20px;font-weight:700">›</span></div>`;
  }else if(pScope==="helper"){
    const lbl=selHelperIds.length?selHelperIds.map(id=>hOf(id).name).filter(Boolean).join(", "):t("all");
    pickUI=`<div class="prem-pick" onclick="openPrintEntityPop('helper')"><div><div class="m" style="font-weight:700;color:var(--p)">✦ ${t("hl")}</div><b style="font-size:15.5px">${esc(lbl)}</b></div><span style="color:var(--p);font-size:20px;font-weight:700">›</span></div>`;
  }else if(pScope==="both"){
    const cLbl=selJobIds.length?selJobIds.map(id=>find(id)?.clientName).filter(Boolean).join(", "):t("all");
    const hLbl=selHelperIds.length?selHelperIds.map(id=>hOf(id).name).filter(Boolean).join(", "):t("all");
    pickUI=`<div class="prem-pick" onclick="openPrintEntityPop('client')"><div><div class="m" style="font-weight:700;color:var(--p)">✦ ${t("cl")}</div><b style="font-size:15.5px">${esc(cLbl)}</b></div><span style="color:var(--p);font-size:20px;font-weight:700">›</span></div>
    <div class="prem-pick" onclick="openPrintEntityPop('helper')"><div><div class="m" style="font-weight:700;color:var(--p)">✦ ${t("hl")}</div><b style="font-size:15.5px">${esc(hLbl)}</b></div><span style="color:var(--p);font-size:20px;font-weight:700">›</span></div>`;
  }

  return `<div class="card"><h3>${t("print")}</h3>
  <label>${t("paperMode")}</label>
  <div class="acts" style="margin-bottom:10px">
    <button type="button" class="ib ${printPaper==='a4'?'sel':''}" style="padding:8px 14px;font-size:13px" onclick="printPaper='a4';render()">📄 ${t("paperA4")}</button>
    <button type="button" class="ib ${printPaper==='thermal'?'sel':''}" style="padding:8px 14px;font-size:13px" onclick="printPaper='thermal';render()">🧾 ${t("paperThermal")}</button>
  </div>
  <label>${t("scope")}</label>
  <div class="prem-pick" onclick="openPrintScopePop()"><div><div class="m" style="font-weight:700;color:var(--p)">✦ ${t("scope")}</div><b style="font-size:16px">${esc(scopeLbl)}</b></div><span style="color:var(--p);font-size:20px;font-weight:700">▾</span></div>
  ${pickUI}
  <h4>${t("pdfFields")}</h4>
  ${fields.map(([k,l])=>`<label class="chkrow"><input type="checkbox" ${pf[k]!==false?"checked":""} onchange="pf['${k}']=this.checked">${l}</label>`).join("")}
  <p class="m">${t("profFixed")}</p>
  <button class="btn" onclick="doPrint()">${t("print")}</button></div>`;
}

function buildPrintPayload(){
  const on=k=>pf[k]!==false, p=db.profile, sc=pScope, isA4=printPaper==="a4";
  const phones=[p.phone,p.phone2].filter(Boolean).map(fmtNum).join(" | ");
  const targetJobs=(sc==="client"||sc==="both")?(selJobIds.length?db.jobs.filter(j=>selJobIds.includes(j.id)):db.jobs):(sc==="all"?db.jobs:[]);
  const targetHelpers=(sc==="helper"||sc==="both")?(selHelperIds.length?db.helpers.filter(h=>selHelperIds.includes(h.id)):db.helpers):(sc==="all"?db.helpers:[]);
  const firstJob=targetJobs.length===1?targetJobs[0]:null;
  const firstInv=firstJob?formatInvDisplay(firstJob.invoiceNo):"";
  const qrPayload=firstJob?((firstInv||"")+" | "+firstJob.clientName+" | "+t("due")+": "+jD(firstJob)):((p.company||p.name||t("app"))+" | "+phones+" | "+today());
  const srvAll=[p.work,p.extraNote].filter(Boolean).join(" · ");

  const head=`<div class="vcard-box">
    <div class="vc-top-row">
      <div class="vc-main">
        ${p.name?`<div class="vc-person">${esc(p.name)}</div>`:""}
        ${p.role?`<div class="vc-role">${esc(p.role)}</div>`:""}
        ${p.company?`<div class="vc-comp">${esc(p.company)}</div>`:""}
        <div class="vc-info">
          ${phones?`<div class="vc-line"><span class="vc-ico">📞</span><span class="vc-val">${esc(phones)}</span></div>`:""}
          ${p.email?`<div class="vc-line"><span class="vc-ico">✉️</span><span class="vc-val">${esc(p.email)}</span></div>`:""}
          ${p.address?`<div class="vc-line"><span class="vc-ico">📍</span><span class="vc-val">${esc(p.address)}</span></div>`:""}
        </div>
      </div>
      ${p.logo?`<div class="vc-logo-mid"><img src="${p.logo}"></div>`:""}
    </div>
    ${srvAll?`<div class="vc-srv-box"><div class="vc-srv-t">${t("srvTitle")}</div><div class="vc-srv-txt">${esc(srvAll)}</div></div>`:""}
  </div>`;

  let body="", plainLines=[p.company||p.name||t("app")];
  if(phones)plainLines.push(phones);
  if(p.email)plainLines.push(p.email);

  targetJobs.forEach(j=>{
    const invClean=formatInvDisplay(j.invoiceNo);
    let s=`<div class="blk"><h3>${on("cinv")&&invClean?`[${esc(fmtNum(invClean))}] `:""}${on("cn")?esc(j.clientName):""}</h3><div class="sub">${[on("ca")?esc(j.clientAddress):"",on("cp")?esc(fmtNum(j.clientPhone)):""].filter(Boolean).join(" · ")}</div>`;
    if(on("cd")&&j.desc)s+=`<p>${esc(j.desc)}</p>`;
    let rows="";
    if(on("cc")){rows+=j.contract.map(c=>`<tr><td>${esc(c.text)}</td><td align="right">${money(c.amount)}</td></tr>`).join("");rows+=j.extras.map(c=>`<tr><td>+ ${esc(c.text)}</td><td align="right">${money(c.amount)}</td></tr>`).join("")}
    if(on("cmatown")&&(j.materialsOwn||[]).length)rows+=j.materialsOwn.map(m=>`<tr><td>${t("matOwn")} (${fd(m.date)}): ${esc(m.text)}</td><td align="right">${money(m.amount)}</td></tr>`).join("");
    if(on("cc")||on("cmatown"))rows+=`<tr class="totr"><th>${t("tot")}</th><th align="right">${money(jT(j))}</th></tr>`;
    if(on("cadv"))rows+=j.advances.map(a=>`<tr><td>${t("adv")} (${fd(a.date)}${a.method?" · "+esc(a.method):""})</td><td align="right">${money(a.amount)}</td></tr>`).join("");
    if(on("cdue"))rows+=`<tr class="duer"><th>${t("due")}</th><th align="right">${money(jD(j))}</th></tr>`;
    if(rows)s+=`<table>${rows}</table>`;
    if(on("cmat")&&(j.materialsUsed||[]).length)s+=`<p><b>${t("matUsed")}:</b></p><ul>${j.materialsUsed.map(m=>`<li>${fd(m.date)}: ${esc(m.text)}</li>`).join("")}</ul>`;
    if(on("cro")&&j.roster.length)s+=`<table style="margin-top:8px"><tr><th>${t("date")}</th><th>${t("hl")}</th><th align="right">${t("pay")}</th></tr>${[...j.roster].sort((a,b)=>a.date.localeCompare(b.date)).map(e=>`<tr><td>${fd(e.date)}</td><td>${e.helpers.map(h=>esc(hOf(h.id).name)).join(", ")}</td><td align="right">${money(rP(e))}</td></tr>`).join("")}</table>`;
    body+=s+"</div>";
    plainLines.push(`${fmtNum(invClean||"")} ${j.clientName} | ${t("tot")}: ${money(jT(j))}, ${t("paid")}: ${money(jP(j))}, ${t("due")}: ${money(jD(j))}`);
  });

  targetHelpers.forEach(h=>{
    const e=entries(h.id), tot=sum(e,x=>x.rate), pd=hPaidOf(h.id);
    let s=`<div class="blk"><h3>${on("hn")?esc(h.name):""}</h3><div class="sub">${[on("ha")?esc(h.address):"",on("hp")?esc(fmtNum(h.phone||"")):""].filter(Boolean).join(" · ")}</div>`;
    s+=`<table><tr><th>${t("date")}</th><th>${t("desc")}</th><th align="right">${t("dRate")}</th></tr>`;
    if(on("hd"))s+=e.map(x=>`<tr><td>${fd(x.entry.date)}</td><td>${esc(x.job.clientName)} — ${esc(x.job.desc)}</td><td align="right">${money(x.rate)}</td></tr>`).join("");
    s+=`</table>`;
    if(on("hpay"))s+=`<p><b>${t("pay")}: ${money(tot)} | ${t("hPaid")}: ${money(pd)} | ${t("hDue")}: ${money(tot-pd)}</b></p>`;
    body+=s+"</div>";
    plainLines.push(`${h.name} | ${t("pay")}: ${money(tot)}, ${t("hDue")}: ${money(tot-pd)}`);
  });

  const footerQr=`<div class="vc-qr-foot"><div class="vc-qr">${qrSvg(qrPayload,isA4?84:68)}<div class="vc-qr-lbl">${firstJob?esc(fmtNum(firstInv)):t("app")}</div></div></div>`;

  const html=`<style>
    .vcard-box{background:linear-gradient(135deg,#064e3b 0%,#15803d 100%);color:#ffffff;padding:13px 15px;border-radius:12px;border:2px solid #064e3b;margin-bottom:14px}
    .vcard-box,.vcard-box *{color:#ffffff}
    .vc-top-row{display:flex;align-items:center;justify-content:space-between;gap:12px}
    .vc-main{flex:1;min-width:0;text-align:left}
    .vc-logo-mid{flex-shrink:0;display:flex;align-items:center;justify-content:center}
    .vc-logo-mid img{width:62px;height:62px;border-radius:50%;object-fit:cover;border:2.5px solid #fef08a;background:#fff}
    .vc-person{font-size:14.5px;font-weight:700;word-break:break-word}
    .vc-role{font-size:12px;color:#dcfce7;margin-bottom:2px;word-break:break-word}
    .vc-comp{font-size:18px;font-weight:800;color:#fef08a;margin:2px 0 5px;word-break:break-word}
    .vc-info{font-size:12px;line-height:1.45;color:#f8fafc}
    .vc-line{display:flex;align-items:center;gap:6px;margin:2px 0}
    .vc-ico{flex-shrink:0;display:inline-block;width:16px;text-align:center}
    .vc-val{flex:1;min-width:0;word-break:break-word}
    .vc-srv-box{margin-top:9px;background:rgba(0,0,0,.22);border:1px solid rgba(255,255,255,.35);border-radius:9px;padding:7px 10px;text-align:left}
    .vc-srv-t{font-weight:800;font-size:12px;color:#fef08a;margin-bottom:2px}
    .vc-srv-txt{font-size:12px;color:#ffffff;line-height:1.4;word-break:break-word}
    .mode-thermal .vcard-box{background:#ffffff;color:#0f172a;border:1.5px solid #0f172a;padding:9px 10px}
    .mode-thermal .vcard-box,.mode-thermal .vcard-box *{color:#0f172a}
    .mode-thermal .vc-logo-mid img{width:46px;height:46px;border:1.5px solid #0f172a}
    .mode-thermal .vc-comp{font-size:14.5px}
    .mode-thermal .vc-srv-box{background:#f8fafc;border:1px solid #0f172a}
    .mode-thermal .vc-qr{border:1.5px solid #0f172a}
    .mode-thermal th,.mode-thermal .totr th,.mode-thermal .duer th{background:#f1f5f9;color:#0f172a}
    .vc-qr-foot{display:flex;justify-content:flex-end;margin-top:12px;padding-top:8px}
    .vc-qr{background:#ffffff;padding:6px;border-radius:10px;text-align:center;color:#0f172a;border:2px solid #15803d;flex-shrink:0}
    .vc-qr-lbl{font-size:10px;font-weight:700;margin-top:2px;color:#0f172a}
    .blk{margin-bottom:14px;padding-bottom:10px;border-bottom:1px solid #cbd5e1;color:#0f172a}
    .blk h3{margin:0 0 3px;font-size:15.5px;color:#0f172a}
    .sub{font-size:12px;color:#334155;margin-bottom:7px}
    table{border-collapse:collapse;width:100%;font-size:12.5px;color:#0f172a}
    th,td{border:1px solid #94a3b8;padding:5px 7px;color:#0f172a}
    th{background:#f1f5f9;color:#0f172a}
    .totr th{background:#e2e8f0;color:#0f172a}
    .duer th{background:#fef2f2;color:#b91c1c}
  </style>${head}${body||"<p>-</p>"}${footerQr}`;

  return {html,text:plainLines.join("\n")};
}

function doPrint(){
  const pData=buildPrintPayload();
  $("printb").className="print-sheet mode-"+printPaper;
  $("printb").innerHTML=`<div id="print_area">${pData.html}</div>`;
  $("printbar").innerHTML=`<button type="button" class="btn" style="margin:0" onclick="triggerNativePrint()">🖨️ ${t("printNow")}</button>
  <button type="button" class="ib" style="padding:10px 15px;font-size:14px" onclick="triggerNativeShare()">📤 ${t("shareNow")}</button>
  <button type="button" class="ib" style="padding:10px 14px;font-size:14px" onclick="closePrintPop()">✕ ${t("closePrint")}</button>`;
  window.__lastPrintText=pData.text;
  $("printpop").classList.add("open");
}
function triggerNativePrint(){try{window.print()}catch(e){toast(t("dlHint"))}}
async function triggerNativeShare(){
  const shareText=window.__lastPrintText||t("app");
  if(navigator.share){try{await navigator.share({title:t("app"),text:shareText});return}catch(e){if(e&&e.name==="AbortError")return}}
  const fullHtml=`<!DOCTYPE html><html lang="bn"><head><meta charset="UTF-8"><title>${t("app")}</title><style>*{box-sizing:border-box}body{font-family:system-ui,"Noto Sans Bengali",sans-serif;padding:16px;color:#0f172a;background:#fff}</style></head><body>${$("print_area").innerHTML}</body></html>`;
  const file=new File([fullHtml],"aajker-kaj-report.html",{type:"text/html"});
  if(navigator.share&&navigator.canShare&&navigator.canShare({files:[file]})){try{await navigator.share({title:t("app"),text:shareText,files:[file]});return}catch(e){}}
  const a=document.createElement("a");a.href=URL.createObjectURL(file);a.download="aajker-kaj-report.html";a.click();toast(t("dlHint"));
}

function aboutLogosHTML(){
  return `<div class="about-logo-grid">
    <a class="about-logo-link" href="https://www.facebook.com/share/1EVdy5oS6n/" target="_blank" rel="noopener noreferrer" aria-label="Facebook">
      <svg viewBox="0 0 24 24" fill="#1877F2" aria-hidden="true">
        <path d="M22 12a10 10 0 1 0-11.56 9.88v-6.99H7.9V12h2.54V9.8c0-2.5 1.49-3.89 3.77-3.89 1.09 0 2.24.2 2.24.2v2.46h-1.26c-1.24 0-1.63.77-1.63 1.56V12h2.78l-.44 2.89h-2.34v6.99A10 10 0 0 0 22 12Z"/>
      </svg>
      <span>Facebook</span>
    </a>
    <a class="about-logo-link" href="https://youtube.com/@tipssharets9142?si=AFngUT5MXCOHXFXX" target="_blank" rel="noopener noreferrer" aria-label="YouTube">
      <svg viewBox="0 0 24 24" fill="#FF0000" aria-hidden="true">
        <path d="M23.5 6.2a3 3 0 0 0-2.11-2.12C19.52 3.58 12 3.58 12 3.58s-7.52 0-9.39.5A3 3 0 0 0 .5 6.2 31.4 31.4 0 0 0 0 12a31.4 31.4 0 0 0 .5 5.8 3 3 0 0 0 2.11 2.12c1.87.5 9.39.5 9.39.5s7.52 0 9.39-.5a3 3 0 0 0 2.11-2.12A31.4 31.4 0 0 0 24 12a31.4 31.4 0 0 0-.5-5.8ZM9.6 15.6V8.4l6.24 3.6-6.24 3.6Z"/>
      </svg>
      <span>YouTube</span>
    </a>
    <a class="about-logo-link" href="https://t.me/arianislamayan32" target="_blank" rel="noopener noreferrer" aria-label="Telegram">
      <svg viewBox="0 0 24 24" fill="#26A5E4" aria-hidden="true">
        <path d="M12 2a10 10 0 1 0 0 20 10 10 0 0 0 0-20Zm4.64 6.84-1.56 7.36c-.12.52-.43.65-.87.4l-2.4-1.77-1.16 1.12c-.13.13-.24.24-.49.24l.17-2.45 4.46-4.03c.19-.17-.04-.27-.3-.1l-5.51 3.47-2.37-.74c-.52-.16-.53-.52.11-.77l9.26-3.57c.43-.16.81.1.67.77Z"/>
      </svg>
      <span>Telegram</span>
    </a>
  </div>`;
}

function settings(){
  const p=db.profile, themeLbl=t(db.theme), langLbl=db.lang==="bn"?"বাংলা":"English";
  return `
  <div class="set-top" onclick="go('profile')"><div class="set-top-l"><div class="set-av">👤</div><div><div style="font-weight:700;font-size:16px">${t("prof")}</div><div class="m">${esc([p.name,fmtNum(p.phone),p.email].filter(Boolean).join(" · ")||t("profSub"))}</div></div></div><span style="color:var(--p);font-size:20px;font-weight:700">›</span></div>
  <div class="set-top" onclick="go('biz')"><div class="set-top-l">${p.logo?`<img class="set-av" src="${p.logo}">`:`<div class="set-av">🏢</div>`}<div><div style="font-weight:700;font-size:16px">${t("bizProf")}</div><div class="m">${esc(p.company||t("bizSub"))}</div></div></div><span style="color:var(--p);font-size:20px;font-weight:700">›</span></div>
  <div class="set-top" onclick="openPrefPop()"><div class="set-top-l"><div class="set-ico">🎨</div><div><div style="font-weight:700;font-size:15.5px">${t("prefSec")}</div><div class="m">${esc(langLbl+" · "+themeLbl)}</div></div></div><span style="color:var(--p);font-size:20px;font-weight:700">›</span></div>
  <div class="set-top" onclick="openSettingsListPop('headlines')"><div class="set-top-l"><div class="set-ico">🏷️</div><div><div style="font-weight:700;font-size:15.5px">${t("hds")} (${fmtNum(db.headlines.length)})</div><div class="m">${t("hdsSub")}</div></div></div><span style="color:var(--p);font-size:20px;font-weight:700">›</span></div>
  <div class="set-top" onclick="openSettingsListPop('descriptions')"><div class="set-top-l"><div class="set-ico">📝</div><div><div style="font-weight:700;font-size:15.5px">${t("descs")} (${fmtNum(db.descriptions.length)})</div><div class="m">${t("descsSub")}</div></div></div><span style="color:var(--p);font-size:20px;font-weight:700">›</span></div>
  <div class="card"><div class="set-h"><span class="set-ico">💾</span><div><div style="font-weight:700">${t("bakSec")}</div><div class="m">${t("bakSub")}</div></div></div><button class="btn ghost" onclick="backup()">${t("bak")}</button></div>
  <div class="card"><div class="set-h"><span class="set-ico">♻️</span><div><div style="font-weight:700">${t("restSec")}</div><div class="m">${t("restSub")}</div></div></div>
    <button class="btn" onclick="$('rf').click()">${t("restPick")}</button>
    <input type="file" id="rf" accept="*/*" style="display:none" onchange="restoreFile(this)">
    <div class="m" id="rname"></div>
    <label>${t("restPaste")}</label><textarea id="rtx" rows="4"></textarea>
    <button class="btn" onclick="restoreText()">${t("restBtn")}</button>
  </div>
  <div class="card"><div class="set-h"><span class="set-ico">ℹ️</span><div><div style="font-weight:700">${t("aboutSec")}</div></div></div>${aboutLogosHTML()}</div>`;
}

function profilePage(){
  const p=db.profile;
  return `<button class="btn ghost" onclick="back()">${t("back")}</button>
  <div class="card"><h3>${t("prof")}</h3>
    <label>${t("name")}</label><input id="pn" value="${esc(p.name||"")}">
    <label>${t("role")}</label><input id="prl" value="${esc(p.role||"")}">
    <label>${t("phone")}</label><input id="pph" type="tel" value="${esc(fmtNum(p.phone||""))}">
    <label>${t("phone2")}</label><input id="pph2" type="tel" value="${esc(fmtNum(p.phone2||""))}">
    <label>${t("email")}</label><input id="pem" type="email" value="${esc(p.email||"")}">
    <button class="btn" onclick="saveAccount()">${t("save")}</button>
  </div>`;
}
function saveAccount(){db.profile={...db.profile,name:v("pn"),role:v("prl"),phone:toEnDigits(v("pph")),phone2:toEnDigits(v("pph2")),email:v("pem")};save();render();toast(t("saved"))}

function bizPage(){
  const p=db.profile;
  return `<button class="btn ghost" onclick="back()">${t("back")}</button>
  <div class="card"><h3>${t("bizProf")}</h3>
    <label>${t("logo")}</label>
    <div class="logo-box">
      <div class="plus-av-wrap" onclick="openNativePicker(img=>{db.profile.logo=img;save();render();toast(t('saved'))},false)">
        ${p.logo?`<img class="set-av" src="${p.logo}">`:`<div class="set-av">🏢</div>`}
        <span class="plus-badge">+</span>
      </div>
      <div><div class="m">${t("photo")}</div>${p.logo?`<button type="button" class="ib del" style="margin-top:6px" onclick="db.profile.logo='';save();render()">${t("del")}</button>`:""}</div>
    </div>
    <label>${t("comp")}</label><input id="pc" value="${esc(p.company||"")}">
    <label>${t("addr")}</label><input id="pa" value="${esc(p.address||"")}">
    <label>${t("work")}</label><textarea id="pw" rows="3">${esc(p.work||"")}</textarea>
    <label>${t("extraNote")}</label><input id="pen" value="${esc(p.extraNote||"")}">
    <button class="btn" onclick="saveBiz()">${t("save")}</button>
  </div>`;
}
function saveBiz(){db.profile={...db.profile,company:v("pc"),address:v("pa"),work:v("pw"),extraNote:v("pen")};save();render();toast(t("saved"))}

function setPref(k,val){db[k]=val;save();render();toast(t("saved"))}
function listEditForm(key,i){
  const c=i===undefined?"":db[key][i];
  $("hlb").innerHTML=`<h3>✦ ${key==="descriptions"?t("desc"):t("head")}</h3><input id="hx" value="${esc(c)}">
  <button type="button" class="btn" onclick="saveListEdit('${key}',${i===undefined?"undefined":i})">${t("save")}</button>
  <button type="button" class="btn ghost" onclick="openSettingsListPop('${key}')">${t("cancel")}</button>`;
  $("hlpop").classList.add("open");
}
function saveListEdit(key,i){const h=$("hx").value.trim();if(!h){toast(t("needH"));return}if(i===undefined)db[key].push(h);else db[key][i]=h;save();render();openSettingsListPop(key);toast(t("saved"))}
function delList(key,i){if(!confirm(t("confirm")))return;db[key].splice(i,1);save();render()}

async function backup(){
  const raw=JSON.stringify(db,null,2);
  const file=new File([raw],"aajker-kaj-backup.json",{type:"application/json"});
  if(navigator.share&&navigator.canShare&&navigator.canShare({files:[file]})){try{await navigator.share({title:t("bak"),files:[file]});return}catch(e){if(e&&e.name==="AbortError")return}}
  const a=document.createElement("a");a.href=URL.createObjectURL(file);a.download="aajker-kaj-backup.json";a.click();toast(t("saved"));
}
function restoreFile(el){const f=el.files[0];if(!f)return;$("rname").textContent=t("restSel")+": "+f.name;const r=new FileReader();r.onload=()=>applyRestore(String(r.result||""));r.onerror=()=>toast(t("restBad"));r.readAsText(f)}
function restoreText(){const txt=$("rtx").value.trim();if(!txt){toast(t("restEmpty"));return}applyRestore(txt)}
function applyRestore(txt){
  let d=null;try{d=JSON.parse(txt.replace(/^\uFEFF/,"").trim())}catch(e){}
  if(!d||!Array.isArray(d.jobs)||!Array.isArray(d.helpers)){toast(t("restBad"));return}
  if(!confirm(t("restConfirm")))return;
  db=Object.assign(defaults(),d);db.profile=Object.assign(defaults().profile,d.profile||{});
  if(!Array.isArray(db.payMethods)||!db.payMethods.length)db.payMethods=["ক্যাশ","বিকাশ","নগদ","রকেট","ব্যাংক"];
  save();view="home";cur=null;history.replaceState({v:"home"},"");render();toast(t("restOk"));
}
function pickJob(a){
  if(!db.jobs.length){toast(t("noItems"));return}
  modal(`<h3>✦ ${t("pickJob")}</h3>`+db.jobs.slice().reverse().map(j=>`<div class="jcard" onclick="closeModal();${a==='adv'?`itemForm('${j.id}','advances')`:`rosterForm('${j.id}')`}"><div>${j.invoiceNo?`<span class="inv-badge">${esc(fmtNum(formatInvDisplay(j.invoiceNo)))}</span> `:""}<b>${esc(j.clientName)}</b><div class="m">${esc(j.desc)}</div></div></div>`).join("")+`<button class="btn ghost" onclick="closeModal()">${t("cancel")}</button>`);
}

addEventListener("online",()=>{triggerSyncCycle()});
addEventListener("offline",()=>{setSyncState("offline")});

history.replaceState({v:"home"},"");
render();
</script>
</body>
</html>
