export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface CashForecast {
  id: string;
  ratePercent: number;
  amount: number;
  score?: number;
  branchCode: string;
  region: string;
  accountId?: string;
  priority: number;
  active: boolean;
  dueDate?: string;
  attempts: number;
  reference: string;
  status?: string;
  effectiveDate: string;
  createdAt: string;
  note?: string;
  currency: string;
  externalId: string;
  term?: number;
  approvedBy: string;
  expiryDate: string;
  updatedAt?: string;
  riskBand: string;
  reasonCode: string;
  channel?: string;
  feeAmount: number;
  limitAmount: number;
  customerId?: string;
  productCode: string;
}
