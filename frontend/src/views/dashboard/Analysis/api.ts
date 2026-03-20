import { defHttp } from '/@/utils/http/axios';

enum Api {
  loginfo = '/sys/loginfo',
  visitInfo = '/sys/visitInfo',
  emissionTrend = '/wmhb/emission/trend',
  yearRangeStatistic = '/wmhb/weightStation/yearRangeStatistic',
  monthRangeStatistic = '/wmhb/weightStation/monthRangeStatistic',
  dateRangeStatistic = '/wmhb/weightStation/dateRangeStatistic',
  garbageTypeData = '/wmhb/weightStation/garbageTypeData'
}
/**
 * 日志统计信息
 * @param params
 */
export const getLoginfo = (params) => defHttp.get({ url: Api.loginfo, params }, { isTransformResponse: false });
/**
 * 访问量信息
 * @param params
 */
export const getVisitInfo = (params) => defHttp.get({ url: Api.visitInfo, params }, { isTransformResponse: false });
/**
 * 超低排放折算值
 * @param params
 */
export const getEmissionTrend = (params) => defHttp.get({ url: Api.emissionTrend, params }, { isTransformResponse: false });
/**
 * 年垃圾趋势
 * @param params
 */
export const yearRangeStatistic = (params) => defHttp.get({ url: Api.yearRangeStatistic, params }, { isTransformResponse: false });
/**
 * 月垃圾趋势
 * @param params
 */
export const monthRangeStatistic = (params) => defHttp.get({ url: Api.monthRangeStatistic, params }, { isTransformResponse: false });
/**
 * 日垃圾趋势
 * @param params
 */
export const dateRangeStatistic = (params) => defHttp.get({ url: Api.dateRangeStatistic, params }, { isTransformResponse: false });
/**
 * 垃圾类型占比
 * @param params
 */
export const garbageTypeData = (params) => defHttp.get({ url: Api.garbageTypeData, params }, { isTransformResponse: false });