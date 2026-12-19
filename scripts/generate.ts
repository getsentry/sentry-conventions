import { generateAttributes } from './generate_attributes';
import { generateMeasurements } from './generate_measurements';
import { generateMetrics } from './generate_metrics';
import { generateOps } from './generate_op';
import { generateSpanTemplates } from './generate_span_templates';

generateOps();
generateMetrics();
generateAttributes();
generateSpanTemplates();
generateMeasurements();
