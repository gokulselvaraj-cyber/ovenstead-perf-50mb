export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface Tariff {
  id: string;
  priority: number;
  updatedAt: string;
  feeAmount?: number;
  createdAt: string;
  term: number;
  ratePercent?: number;
  accountId: string;
  branchCode: string;
  region?: string;
  channel: string;
  note: string;
  active?: boolean;
  score: number;
  reference: string;
  reasonCode?: string;
  expiryDate: string;
  approvedBy: string;
  amount?: number;
  limitAmount: number;
  status: string;
  dueDate?: string;
  attempts: number;
  riskBand: string;
  currency?: string;
  externalId: string;
  productCode: string;
  effectiveDate?: string;
  customerId: string;
}
