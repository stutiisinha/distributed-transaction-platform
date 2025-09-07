from fastapi import FastAPI
from pydantic import BaseModel, Field
import numpy as np

app = FastAPI(title="Anomaly Detector", version="0.1.0")

class ScoresRequest(BaseModel):
    values: list[float] = Field(default_factory=list)

class ScoresResponse(BaseModel):
    zscores: list[float]
    anomalies: list[int]  # indices where |z| >= 3

@app.post("/zscores", response_model=ScoresResponse)
def zscores(req: ScoresRequest):
    arr = np.array(req.values, dtype=float)
    if arr.size == 0:
        return ScoresResponse(zscores=[], anomalies=[])
    mu = float(arr.mean())
    sigma = float(arr.std() or 1.0)
    z = (arr - mu) / sigma
    anomalies = [int(i) for i, v in enumerate(z) if abs(v) >= 3.0]
    return ScoresResponse(zscores=[float(v) for v in z], anomalies=anomalies)
