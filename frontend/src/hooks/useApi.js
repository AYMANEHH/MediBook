import { useEffect, useState } from "react";
import { api, problem } from "../services/api";
export function useApi(url, delay = 0) {
  const [result, set] = useState({});
  useEffect(() => {
    const controller = new AbortController();
    const timer = setTimeout(
      () =>
        api
          .get(url, { signal: controller.signal })
          .then(({ data }) => set({ url, data }))
          .catch((e) => {
            if (!controller.signal.aborted) set({ url, error: problem(e) });
          }),
      delay,
    );
    return () => {
      clearTimeout(timer);
      controller.abort();
    };
  }, [url, delay]);
  return result.url === url ? result : {};
}
