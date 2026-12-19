// This is an auto-generated file. Do not edit!

/**
 * The attribute that replaces each legacy span measurement, by measurement key, as defined in
 * `model/measurements`. Measurements without a replacement attribute are left out.
 */
export const MEASUREMENT_ATTRIBUTES: Readonly<Record<string, string>> = {
  app_start_cold: 'app.vitals.start.cold.value',
  app_start_warm: 'app.vitals.start.warm.value',
  cls: 'browser.web_vital.cls.value',
  fcp: 'browser.web_vital.fcp.value',
  fp: 'browser.web_vital.fp.value',
  frames_frozen: 'app.vitals.frames.frozen.count',
  frames_frozen_rate: 'app.vitals.frames.frozen.rate',
  frames_slow: 'app.vitals.frames.slow.count',
  frames_slow_rate: 'app.vitals.frames.slow.rate',
  frames_total: 'app.vitals.frames.total.count',
  inp: 'browser.web_vital.inp.value',
  lcp: 'browser.web_vital.lcp.value',
  stall_percentage: 'app.vitals.stall.percentage',
  stall_total_time: 'app.vitals.stall.duration',
  ttfb: 'browser.web_vital.ttfb.value',
  'ttfb.requesttime': 'browser.web_vital.ttfb.request_time',
};
