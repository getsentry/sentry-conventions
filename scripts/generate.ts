import { generateAttributes } from './generate_attributes';
import { generateMetrics } from './generate_metrics';
import { generateOps } from './generate_op';
import { generateSpans } from './generate_spans';

generateOps();
generateMetrics();
generateAttributes();
generateSpans();
