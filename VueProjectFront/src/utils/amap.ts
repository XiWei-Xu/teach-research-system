
export const AMAP_KEY = '';       
export const AMAP_SECURITY = '';   

let loadPromise: Promise<any> | null = null;

/** 是否已配置 Key */
export function hasAMapKey(): boolean {
    return !!AMAP_KEY;
}

/** 动态加载 AMap，返回 window.AMap。未配置 key 时 reject(Error('NO_KEY'))。 */
export function loadAMap(): Promise<any> {
    const w = window as any;
    if (w.AMap) return Promise.resolve(w.AMap);
    if (loadPromise) return loadPromise;
    if (!AMAP_KEY) return Promise.reject(new Error('NO_KEY'));

    if (AMAP_SECURITY) {
        w._AMapSecurityConfig = { securityJsCode: AMAP_SECURITY };
    }

    loadPromise = new Promise((resolve, reject) => {
        const script = document.createElement('script');
        script.src =
            'https://webapi.amap.com/maps?v=2.0&key=' +
            AMAP_KEY +
            '&plugin=AMap.HeatMap,AMap.ToolBar,AMap.Scale';
        script.async = true;
        script.onerror = () => {
            loadPromise = null;
            reject(new Error('LOAD_FAIL'));
        };
        script.onload = () => resolve(w.AMap);
        document.head.appendChild(script);
    });
    return loadPromise;
}
