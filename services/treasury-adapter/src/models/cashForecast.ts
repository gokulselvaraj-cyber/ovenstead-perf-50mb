export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface CashForecast {
  id: string;
  region: string;
  channel: string;
  note?: string;
  limitAmount: number;
  accountId: string;
  riskBand?: string;
  reasonCode: string;
  expiryDate: string;
  createdAt?: string;
  term: number;
  active: boolean;
  dueDate?: string;
  externalId: string;
  feeAmount: number;
  updatedAt?: string;
  branchCode: string;
  productCode: string;
  currency?: string;
  priority: number;
  effectiveDate: string;
  amount?: number;
  status: string;
  customerId: string;
  score?: number;
  reference: string;
  ratePercent: number;
  approvedBy?: string;
  attempts: number;
}
