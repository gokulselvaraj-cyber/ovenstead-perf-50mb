export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';

export interface Bundle {
  id: string;
  feeAmount: number;
  channel: string;
  reference?: string;
  productCode: string;
  dueDate: string;
  expiryDate?: string;
  updatedAt: string;
  score: number;
  approvedBy?: string;
  createdAt: string;
  active: boolean;
  status?: string;
  limitAmount: number;
  riskBand: string;
  region?: string;
  attempts: number;
  reasonCode: string;
  note?: string;
  externalId: string;
  term: number;
  amount?: number;
  currency: string;
  ratePercent: number;
  accountId?: string;
  effectiveDate: string;
  branchCode: string;
  priority?: number;
  customerId: string;
}
