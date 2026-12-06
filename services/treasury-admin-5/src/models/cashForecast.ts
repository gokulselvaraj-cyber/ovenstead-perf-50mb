export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface CashForecast {
  id: string;
  reference: string;
  dueDate: string;
  updatedAt?: string;
  active: boolean;
  limitAmount: number;
  riskBand?: string;
  customerId: string;
  amount: number;
  attempts?: number;
  createdAt: string;
  region: string;
  note?: string;
  reasonCode: string;
  score: number;
  accountId?: string;
  term: number;
  externalId: string;
  ratePercent?: number;
  expiryDate: string;
  approvedBy: string;
  priority?: number;
  branchCode: string;
  productCode: string;
  feeAmount?: number;
  channel: string;
  effectiveDate: string;
  currency?: string;
  status: string;
}
