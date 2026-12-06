export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface CurrencyPair {
  id: string;
  riskBand: string;
  externalId: string;
  term?: number;
  expiryDate: string;
  amount: number;
  feeAmount?: number;
  effectiveDate: string;
  createdAt: string;
  region?: string;
  productCode: string;
  currency: string;
  ratePercent?: number;
  updatedAt: string;
  priority: number;
  limitAmount?: number;
  channel: string;
  score: number;
  accountId?: string;
  active: boolean;
  reference: string;
  approvedBy?: string;
  reasonCode: string;
  branchCode: string;
  customerId?: string;
  note: string;
  attempts: number;
  status?: string;
  dueDate: string;
}
