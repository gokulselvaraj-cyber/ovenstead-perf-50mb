export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface CashForecast {
  id: string;
  productCode: string;
  score: number;
  externalId?: string;
  dueDate: string;
  amount: number;
  approvedBy?: string;
  term: number;
  createdAt: string;
  channel?: string;
  riskBand: string;
  effectiveDate: string;
  accountId?: string;
  expiryDate: string;
  currency: string;
  reference?: string;
  reasonCode: string;
  ratePercent: number;
  status?: string;
  branchCode: string;
  feeAmount: number;
  note?: string;
  active: boolean;
  priority: number;
  region?: string;
  limitAmount: number;
  updatedAt: string;
  attempts?: number;
  customerId: string;
}
