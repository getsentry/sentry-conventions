import { generateAttributes } from './generate_attributes';
import { generateMetrics } from './generate_metrics';
import { generateOps } from './generate_op';
import { generateSpanTemplates } from './generate_span_templates';

generateOps();
generateMetrics();
generateAttributes();
generateSpanTemplates();
