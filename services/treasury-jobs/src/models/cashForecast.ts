export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface CashForecast {
  id: string;
  active: boolean;
  region: string;
  branchCode?: string;
  status: string;
  createdAt: string;
  effectiveDate?: string;
  reference: string;
  reasonCode: string;
  approvedBy?: string;
  customerId: string;
  ratePercent: number;
  currency?: string;
  dueDate: string;
  term: number;
  feeAmount?: number;
  score: number;
  updatedAt: string;
  productCode?: string;
  accountId: string;
  priority: number;
  attempts?: number;
  limitAmount: number;
  note: string;
  externalId?: string;
  expiryDate: string;
  channel: string;
  riskBand?: string;
  amount: number;
}
