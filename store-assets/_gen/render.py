#!/usr/bin/env python3
"""Render the Play Store feature graphic and framed screenshots in the LahLah family style.

  python3 store-assets/_gen/render.py <folder with home.png filters.png text.png dark.png>

The inputs are raw 1080x2400 emulator screenshots. Needs Pillow and Playwright (Chromium).
"""
import base64, io, os, sys
from PIL import Image
from playwright.sync_api import sync_playwright

OUT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
FG = os.path.join(OUT, "../app/src/main/res/drawable-nodpi/ic_launcher_foreground.png")
SHOTS = [("home", "1_scan", "Scan in seconds", "Edges found and straightened for you"),
         ("filters", "2_filters", "Clean, clear pages", "Eight one-tap filters"),
         ("text", "3_text", "Read the text", "OCR on your phone, ready to copy"),
         ("dark", "4_dark", "Light or dark", "Your scans stay on your device")]
FONT = "font-family:-apple-system,'Segoe UI',Roboto,Helvetica,Arial,sans-serif"
PAPER = "linear-gradient(135deg,#FBF9F4,#ECE9E0)"


def uri(image):
    buffer = io.BytesIO(); image.save(buffer, "PNG")
    return "data:image/png;base64," + base64.b64encode(buffer.getvalue()).decode()


with sync_playwright() as p:
    browser = p.chromium.launch()

    def shoot(html, width, height, path):
        page = browser.new_page(viewport={"width": width, "height": height})
        page.set_content(f"<style>*{{margin:0;box-sizing:border-box;{FONT}}}</style>{html}")
        page.wait_for_timeout(500)
        page.screenshot(path=path); page.close()
        Image.open(path).convert("RGB").save(path)
        print(path)

    for source, name, title, sub in SHOTS:
        raw = Image.open(os.path.join(sys.argv[1], source + ".png")).convert("RGB").crop((0, 80, 1080, 2400))
        shoot(f"""<div style="width:1080px;height:1920px;overflow:hidden;background:{PAPER};text-align:center;padding-top:104px">
          <div style="font-size:78px;font-weight:800;letter-spacing:-2px;color:#1C1B19">{title}</div>
          <div style="font-size:39px;font-weight:600;margin-top:16px;color:#B24A18">{sub}</div>
          <img src="{uri(raw)}" style="width:690px;margin-top:64px;border-radius:56px;border:14px solid #1C1B19;box-shadow:0 30px 70px rgba(0,0,0,.22)">
        </div>""", 1080, 1920, os.path.join(OUT, "screenshots", name + ".png"))

    icon = Image.open(FG)
    shoot(f"""<div style="width:1024px;height:500px;overflow:hidden;background:{PAPER};display:flex;align-items:center;padding:0 72px">
      <div style="flex:1;color:#1C1B19"><div style="font-size:72px;font-weight:800;letter-spacing:-2px">LahLah Scan</div>
      <div style="font-size:29px;font-weight:700;margin-top:12px;color:#B24A18">Paper to PDF, on your phone</div>
      <div style="font-size:22px;margin-top:18px;color:#4A4741;line-height:1.45;max-width:440px">Scan, clean up, read the text and share. Your documents are never uploaded.</div></div>
      <img src="{uri(icon)}" style="width:400px;height:400px;margin-right:-30px;transform:scale(1.25)"></div>""",
          1024, 500, os.path.join(OUT, "feature-1024x500.png"))
    browser.close()
